package br.itb.projeto.seuprojeto.model.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.itb.projeto.seuprojeto.model.entity.Projeto;

@Repository
public interface ProdutoRepository extends JpaRepository<Projeto, Long> {

	List<Projeto> findByStatusProduto(String statusProduto);

	Optional<Projeto> findByCodigoBarras(String codigoBarras);

}
