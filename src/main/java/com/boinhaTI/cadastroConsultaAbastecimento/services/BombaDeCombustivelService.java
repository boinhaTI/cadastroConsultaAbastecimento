package com.boinhaTI.cadastroConsultaAbastecimento.services;

import com.boinhaTI.cadastroConsultaAbastecimento.entity.BombaDeCombustivel;
import com.boinhaTI.cadastroConsultaAbastecimento.repository.BombaDeCombustivelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {

    private final BombaDeCombustivelRepository bombaDeCombustivelRepository;

    public void criar(BombaDeCombustivel bombaDeCombustivel) {
        bombaDeCombustivelRepository.save(bombaDeCombustivel);
    }

    public BombaDeCombustivel buscarBombaDeCombustivelPorId(Integer id) {
        return bombaDeCombustivelRepository.findById(id).orElseThrow(() -> new RuntimeException("Bomba não encontrada"));
    }
    public List<BombaDeCombustivel> buscarTodasBombaDeCombustivel() {
        return bombaDeCombustivelRepository.findAll();
    }

    @Transactional
    public void deletarBombaCombustivel(Integer id) {
        bombaDeCombustivelRepository.deleteById(id);
    }

    public BombaDeCombustivel alterarBombaCombustivel(Integer id, BombaDeCombustivel bombaDeCombustivel) {

        BombaDeCombustivel bomba = buscarBombaDeCombustivelPorId(id);
        bombaDeCombustivel.setId(bomba.getId());
        bombaDeCombustivelRepository.save(bombaDeCombustivel);
        return bombaDeCombustivel;
    }
}
