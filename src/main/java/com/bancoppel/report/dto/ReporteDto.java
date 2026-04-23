package com.bancoppel.report.dto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReporteDto {
    private String fecha;
    private Integer solicitadas;
    private Integer efectuadas;
    private Integer correctas;
    private Integer status200;
    private Integer status204;

}
