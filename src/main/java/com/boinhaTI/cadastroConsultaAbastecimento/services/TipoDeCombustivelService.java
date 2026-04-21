package com.boinhaTI.cadastroConsultaAbastecimento.services;

import com.boinhaTI.cadastroConsultaAbastecimento.entity.TiposDeCombustivel;
import com.boinhaTI.cadastroConsultaAbastecimento.repository.TipoDeCombustivelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TipoDeCombustivelService {

    private final TipoDeCombustivelRepository tipoDeCombustivelRepository;

    public void criar(TiposDeCombustivel tiposDeCombustivel) {
        tipoDeCombustivelRepository.save(tiposDeCombustivel);
    }

    public TiposDeCombustivel buscartiposDeCombustivelPorId(Integer id) {
        return tipoDeCombustivelRepository.findById(id).orElseThrow(() -> new RuntimeException("Combustivel" +
                " não encontrada"));
    }

    @Transactional
    public void deletarTiposDeCombustivel(Integer id) {
        tipoDeCombustivelRepository.deleteById(id);
    }

    public TiposDeCombustivel alterarTiposDeCombustivel(Integer id, TiposDeCombustivel tiposDeCombustivel) {

        TiposDeCombustivel bomba = buscartiposDeCombustivelPorId(id);
        tiposDeCombustivel.setId(bomba.getId());
        tipoDeCombustivelRepository.save(tiposDeCombustivel);
        return tiposDeCombustivel;
    }
}
