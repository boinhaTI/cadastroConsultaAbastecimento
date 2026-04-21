package com.boinhaTI.cadastroConsultaAbastecimento.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "tipos_de_combustivel")
@AllArgsConstructor
@RequiredArgsConstructor
@Data
@Builder
public class TiposDeCombustivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nome")
    private String nome;
    @Column(name = "preco_por_litro")
    private BigDecimal precoPorLitro;
}
