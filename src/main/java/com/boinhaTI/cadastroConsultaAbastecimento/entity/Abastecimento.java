package com.boinhaTI.cadastroConsultaAbastecimento.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "abastecimento")
@AllArgsConstructor
@RequiredArgsConstructor
@Data
@Builder
public class Abastecimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne
    @JoinColumn(name = "bomba_id")
    private BombaDeCombustivel bombaDeCombustivel;
    @Column(name = "data_do_abastecimento")
    private LocalDate dataAbastecimento;
    @Column(name = "valor_total")
    private BigDecimal valorTotal;
    @Column(name = "quantidade_litros")
    private Integer quantidadeLitros;
}
