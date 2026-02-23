package com.exSistema.de.Gestao.de.Pagamentosample.demo.model; // Verifique se o package bate com a sua pasta

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) // Estratégia de Herança para o Banco de Dados
@DiscriminatorColumn(name = "tipo_pagamento") // Coluna que identificará se é Pix ou Cartão no MySQL
public abstract class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double valor;

    // --- POLIMORFISMO ---
    // Método abstrato: as classes filhas serão obrigadas a implementar sua própria lógica
    public abstract String processar();

    // --- SOBRECARGA (OVERLOAD) ---
    // Método 1: Desconto simples por porcentagem
    public void aplicarDesconto(double porcentagem) {
        this.valor -= this.valor * (porcentagem / 100);
    }

    // Método 2: Desconto com valor fixo e um cupom (mesma assinatura, parâmetros diferentes)
    public void aplicarDesconto(double valorFixo, String cupom) {
        System.out.println("Aplicando cupom promocional: " + cupom);
        this.valor -= valorFixo;
    }
}

