package br.itb.projeto.seuprojeto.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.itb.projeto.seuprojeto.model.entity.Projeto;
import br.itb.projeto.seuprojeto.model.repository.ProdutoRepository;
import jakarta.transaction.Transactional;

@Service
public class ProdutoService {

	private ProdutoRepository produtoRepository;

	public ProdutoService(ProdutoRepository produtoRepository) {
		super();
		this.produtoRepository = produtoRepository;
	}

	public Projeto findById(long id) {
		Optional<Projeto> produto = produtoRepository.findById(id);
		if(produto.isPresent()) {
			return produto.get();
		}
		return null;
	}
	
	public Projeto findByCodBarras(String codigoBarras) {
		Optional<Projeto> produto = produtoRepository.findByCodigoBarras(codigoBarras);
		if(produto.isPresent()) {
			return produto.get();
		}
		return null;
	}

	public List<Projeto> findAll() {
		List<Projeto> produtos = produtoRepository.findAll();
		return produtos;
	}
	
	public List<Projeto> findAllByStatus(String statusProduto) {
		List<Projeto> produtos = produtoRepository.findByStatusProduto(statusProduto);
		return produtos;
	}
	
	@Transactional
	public Projeto create(Projeto produto) {

		produto.setFoto(null);
		produto.setStatusProduto("ATIVO");
		
		return produtoRepository.save(produto);
	}
	
	@Transactional
	public Projeto createComFoto(MultipartFile file, Projeto produto) {
		
		if (file != null && file.getSize() > 0) {
			try {
				produto.setFoto(file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			produto.setFoto(null);
		}
		produto.setStatusProduto("ATIVO");
		
		return produtoRepository.save(produto);
	}
	
	@Transactional
	public Projeto inativar(long id) {
		Optional<Projeto> _produto = 
				produtoRepository.findById(id);
		
		if (_produto.isPresent()) {
			Projeto produtoAtualizado = _produto.get();
			produtoAtualizado.setStatusProduto("INATIVO");
			
			return produtoRepository.save(produtoAtualizado);
		}
		return null;
	}
	
	@Transactional
	public Projeto reativar(long id) {
		Optional<Projeto> _produto = 
				produtoRepository.findById(id);
		
		if (_produto.isPresent()) {
			Projeto produtoAtualizado = _produto.get();
			produtoAtualizado.setStatusProduto("ATIVO");
			
			return produtoRepository.save(produtoAtualizado);
		}
		return null;
	}
		
	@Transactional
	public Projeto alterar(MultipartFile file, long id, Projeto produto) {
		Optional<Projeto> _produto = produtoRepository.findById(id);

		if (_produto.isPresent()) {
			Projeto produtoAtualizado = _produto.get();
			
			produtoAtualizado.setPreco(produto.getPreco());
			produtoAtualizado.setCategoria(produto.getCategoria());
			produtoAtualizado.setNome(produto.getNome());
			produtoAtualizado.setDescricao(produto.getDescricao());
			
			if (file != null && file.getSize() > 0) {
				try {
					produtoAtualizado.setFoto(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
			} 

			return produtoRepository.save(produtoAtualizado);
		}
		return null;
	}

	public Projeto addCardapio(long id) {
		Optional<Projeto> _produto = 
				produtoRepository.findById(id);
		
		if (_produto.isPresent()) {
			Projeto produtoAtualizado = _produto.get();
			produtoAtualizado.setStatusProduto("CARDAPIO");
			
			return produtoRepository.save(produtoAtualizado);
		}
		return null;
	}

}
