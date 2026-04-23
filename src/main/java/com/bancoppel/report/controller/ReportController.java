package com.bancoppel.report.controller;

import com.bancoppel.report.service.ReportServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    @Autowired
    ReportServiceImpl service;

 @GetMapping("/pdf-fecha")
    public ResponseEntity<byte[]> downloadedFecha(@RequestParam(name = "fechaInicio") String fechaInicio, @RequestParam(name = "fechaFin") String fechaFin){
        byte[] reporteFecha = service.exportPdfFechas(new HashMap<>());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.inline().build());
        return new ResponseEntity<>(reporteFecha, headers, HttpStatus.OK);
    }

}
