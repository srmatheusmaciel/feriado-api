package br.edu.infnet.feriado_api.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.edu.infnet.feriado_api.client.dto.FeriadoDTO;

@FeignClient(name = "brasilApi", url = "https://brasilapi.com.br/api")
public interface BrasilApiClient {

    @GetMapping("/feriados/v1/{ano}")
    List<FeriadoDTO> getFeriados(@PathVariable("ano") int ano);

}
