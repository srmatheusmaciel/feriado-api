package br.edu.infnet.feriado_api.client.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class FeriadoDTO {

    private LocalDate date;
    private String name;
    private String type;

}
