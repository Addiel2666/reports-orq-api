package com.bancoppel.report.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app.correos")
public class ConfigCorreosDto {

    private List<String> features;

}
