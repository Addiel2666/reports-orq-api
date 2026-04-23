package com.bancoppel.report.service;

import com.bancoppel.report.constantes.ConstantesRepo;
import com.bancoppel.report.dto.ConfigCorreosDto;
import com.bancoppel.report.dto.ReporteDto;
import com.bancoppel.report.repository.OrquestadorRespuestaRepository;
import com.bancoppel.report.repository.OrquestadorSolicitudRepository;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class ReportServiceImpl implements IReportService{

    private static final Logger logger = LoggerFactory.getLogger(ReportServiceImpl.class);

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    OrquestadorSolicitudRepository solicitudRepo;

    @Autowired
    OrquestadorRespuestaRepository respuestaRepository;

    private final ConfigCorreosDto configCorreosDto;

    @Autowired
    public ReportServiceImpl(ConfigCorreosDto configCorreosDto) {
        this.configCorreosDto = configCorreosDto;
    }


    public byte[] exportPdfFechas(HashMap<String, Object> objectObjectHashMap) {


        LocalDate primerDia = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth());
        LocalDate hoy = LocalDate.now();
        LocalDate ultimoDia = hoy.with(TemporalAdjusters.lastDayOfMonth());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String diaUno = primerDia.format(formatter);
        String diaUltimo = ultimoDia.format(formatter);
        Integer consultasSolicitadas;
        Integer consultaEfectuadas;
        Integer consultaEfectuadas200;
        LocalDateTime inicio = LocalDate.parse(diaUno).atStartOfDay();
        LocalDateTime fin = LocalDate.parse(diaUltimo).atStartOfDay();
        logger.info("Esto inicio {} y fin {} ",inicio.getDayOfMonth(), fin.getDayOfMonth());
        List<ReporteDto> lista = new ArrayList<>();
        try {
            LocalDateTime ahora = LocalDateTime.now();
            DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            String fechaComoTexto = ahora.format(formateador);
            String mes = null;
            if(ahora.getMonthValue() < 10){
                mes = ConstantesRepo.NUMBER_ZERO.concat(String.valueOf(ahora.getMonthValue()));
            }else{
                mes = String.valueOf(ahora.getMonthValue());
            }
            for(int ini = 1; ini<=fin.getDayOfMonth(); ini ++){
                String fechaConteo;
                String diaMes;
                if(ini<10){
                    diaMes = ConstantesRepo.NUMBER_ZERO.concat(String.valueOf(ini));
                }else{
                    diaMes = String.valueOf(ini);
                }
                fechaConteo = diaMes.concat("-").concat(mes).concat("-").concat(String.valueOf(ahora.getYear()));
                logger.info("Esto es fechaConteo {}",fechaConteo);
                consultasSolicitadas = solicitudRepo.contadorSolicitudRango(inicio,fin);
                consultaEfectuadas = respuestaRepository.contadorRespuestaRango(inicio,fin);
                consultaEfectuadas200 = respuestaRepository.contadorRespuestaRangoCompleto(inicio,fin);
                lista.add(
                        new ReporteDto(fechaConteo,consultasSolicitadas, consultaEfectuadas, consultaEfectuadas200,consultaEfectuadas200,consultaEfectuadas200)
                );
            }


            InputStream reportStream = getClass().getResourceAsStream("/reportes/reportes.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(lista);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, objectObjectHashMap, dataSource);

            byte[] reporteFecha = JasperExportManager.exportReportToPdf(jasperPrint);

            try {
                sendReportByMail(reporteFecha);
            } catch (MailException e) {
                logger.warn("No se pudo enviar el correo del reporte. Asegúrate de configurar MAIL_USERNAME y MAIL_PASSWORD como variables de entorno.", e);
            }

            return reporteFecha;

        } catch (Exception e) {
            logger.error("Error al generar el reporte PDF", e);
            throw new RuntimeException(e);
        }

    }

    private void sendReportByMail(byte[] reporteFecha) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        String[] listaDestino = configCorreosDto.getFeatures().toArray(new String[0]);
        helper.setReplyTo("noreply@bancoppel.com");
        helper.setTo(listaDestino);

        helper.setSubject("Reporte de proveedores");
        helper.setText("Se manda del PDF para los destinatarios");
        helper.addAttachment("Reporte_Consultas.pdf", new ByteArrayResource(reporteFecha));
        mailSender.send(message);
        logger.info("Reporte enviado exitosamente a {} destinatarios", listaDestino.length);
    }
}
