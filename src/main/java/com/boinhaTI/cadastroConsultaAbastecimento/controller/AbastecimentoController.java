package com.boinhaTI.cadastroConsultaAbastecimento.controller;

import com.boinhaTI.cadastroConsultaAbastecimento.entity.Abastecimento;
import com.boinhaTI.cadastroConsultaAbastecimento.services.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/abastecimento")
@RequiredArgsConstructor
public class AbastecimentoController {

    private final AbastecimentoService abastecimentoService;
    @PostMapping
    public ResponseEntity<String> abastecer(@RequestBody Abastecimento abastecimento) {
        abastecimentoService.abastecer(abastecimento.getId(), abastecimento.getQuantidadeLitros());
        return ResponseEntity.status(HttpStatus.CREATED).body("Abastecimento realizado com sucesso!");
    }

    @GetMapping
    public ResponseEntity<List<Abastecimento>> buscarAbastecimentos() {
        List<Abastecimento> abastecimentos = abastecimentoService.buscarAbastecimentos();
        return ResponseEntity.ok(abastecimentos);
    }
}
