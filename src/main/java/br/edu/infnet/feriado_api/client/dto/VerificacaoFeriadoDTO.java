package br.edu.infnet.feriado_api.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerificacaoFeriadoDTO {

    private boolean isHoliday;
    private String holidayName;

}