package com.boinhaTI.cadastroConsultaAbastecimento.services;

import com.boinhaTI.cadastroConsultaAbastecimento.entity.Abastecimento;
import com.boinhaTI.cadastroConsultaAbastecimento.entity.BombaDeCombustivel;
import com.boinhaTI.cadastroConsultaAbastecimento.repository.AbastecimentoRepository;
import com.boinhaTI.cadastroConsultaAbastecimento.repository.BombaDeCombustivelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {

    private final AbastecimentoRepository abastecimentoRepository;
    private final BombaDeCombustivelService bombaDeCombustivelService;

    public void abastecer(Integer idBomba, Integer litros) {
        BombaDeCombustivel bomba = bombaDeCombustivelService.buscarBombaDeCombustivelPorId(idBomba);
        BigDecimal valorTotal = bomba.getTiposDeCombustivel().getPrecoPorLitro().multiply(BigDecimal
                .valueOf(litros));

        Abastecimento abastecimento = Abastecimento.builder()
                .dataAbastecimento(LocalDate.now())
                .bombaDeCombustivel(bomba)
                .valorTotal(valorTotal)
                .quantidadeLitros(litros)
                .build();

        abastecimentoRepository.save(abastecimento);
    }

    public List<Abastecimento> buscarAbastecimentos() {
        return abastecimentoRepository.findAll();
    }

}
