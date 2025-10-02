package br.com.aweb.sistema_manutencao.model;


import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class SistemaManutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 3, max = 100)
    @NotBlank
    @Column(nullable = false, length = 100)
    private String nomeSolicitante;

    @NotBlank
    @Column(nullable = false, length = 500)
    private String descricaoProblema;

    @Column(nullable = false)
    private LocalDateTime dataSolicitacao = LocalDateTime.now();

    @DateTimeFormat(iso = ISO.DATE_TIME)
    @Column(nullable = true)
    private LocalDateTime dataEncerramento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusManutencao status = StatusManutencao.ABERTA;
}