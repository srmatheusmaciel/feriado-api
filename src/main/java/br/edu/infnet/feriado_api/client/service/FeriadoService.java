package br.edu.infnet.feriado_api.client.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.edu.infnet.feriado_api.client.BrasilApiClient;
import br.edu.infnet.feriado_api.client.dto.FeriadoDTO;
import br.edu.infnet.feriado_api.client.dto.VerificacaoFeriadoDTO;

@Service
public class FeriadoService {

    private final BrasilApiClient brasilApiClient;

    public FeriadoService(BrasilApiClient brasilApiClient) {
        this.brasilApiClient = brasilApiClient;
    }

    public VerificacaoFeriadoDTO verificarFeriado(LocalDate data) {
        int ano = data.getYear();

        List<FeriadoDTO> feriadosDoAno = brasilApiClient.getFeriados(ano);

        Optional<FeriadoDTO> feriadoEncontrado = feriadosDoAno.stream()
                .filter(feriado -> feriado.getDate().equals(data))
                .findFirst();

        if (feriadoEncontrado.isPresent()) {
            return new VerificacaoFeriadoDTO(true, feriadoEncontrado.get().getName());
        } else {
            return new VerificacaoFeriadoDTO(false, null);
        }
    }
}
