package br.com.aweb.sistema_manutencao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.aweb.sistema_manutencao.model.SistemaManutencao;

public interface SistemaManutencaoRepository extends JpaRepository<SistemaManutencao, Long> {
}

