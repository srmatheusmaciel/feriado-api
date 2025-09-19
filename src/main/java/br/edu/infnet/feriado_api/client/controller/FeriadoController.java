package br.edu.infnet.feriado_api.client.controller;

import br.edu.infnet.feriado_api.client.dto.VerificacaoFeriadoDTO;
import br.edu.infnet.feriado_api.client.service.FeriadoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/feriados")
public class FeriadoController {

    private final FeriadoService feriadoService;

    public FeriadoController(FeriadoService feriadoService) {
        this.feriadoService = feriadoService;
    }

    @GetMapping("/verificar")
    public ResponseEntity<VerificacaoFeriadoDTO> verificarFeriado(
            @RequestParam("data") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {

        VerificacaoFeriadoDTO resultado = feriadoService.verificarFeriado(data);
        return ResponseEntity.ok(resultado);
    }
}