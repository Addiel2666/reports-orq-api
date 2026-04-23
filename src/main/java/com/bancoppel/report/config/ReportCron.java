package com.bancoppel.report.config;

import com.bancoppel.report.service.IReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class ReportCron {

    @Autowired
    IReportService reportService;

    @Scheduled(fixedRate = 5000)
    public void reportCurrentTime(){
        reportService.exportPdfFechas(new HashMap<>());
    }

}
