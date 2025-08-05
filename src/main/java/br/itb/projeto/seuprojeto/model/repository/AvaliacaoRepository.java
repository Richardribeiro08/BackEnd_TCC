package br.itb.projeto.seuprojeto.model.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.itb.projeto.seuprojeto.model.entity.Avaliacao;
import br.itb.projeto.seuprojeto.model.entity.Projeto;

@Repository
public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {

	List<Avaliacao> findByProduto(Optional<Projeto> produto);

	List<Avaliacao> findByProdutoAndStatusAvaliacao(Optional<Projeto> produto, String statusAvaliacao);
}
