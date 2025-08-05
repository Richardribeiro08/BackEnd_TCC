package br.itb.projeto.seuprojeto.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.itb.projeto.seuprojeto.model.entity.Projeto;
import br.itb.projeto.seuprojeto.rest.response.MessageResponse;
import br.itb.projeto.seuprojeto.service.ProdutoService;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

	private ProdutoService produtoService;
	// Source -> Generate Constructor using Fields...
	public ProdutoController(ProdutoService produtoService) {
		super();
		this.produtoService = produtoService;
	}
		
	@GetMapping("/findById/{id}")
	public ResponseEntity<Projeto> findById(@PathVariable long id) {
		Projeto produto = produtoService.findById(id);
		return new ResponseEntity<Projeto>(produto, HttpStatus.OK);
	}
	
	@GetMapping("findByCodBarras/{codBarras}")
	public ResponseEntity<?> findByCodBarras(@PathVariable String codBarras) {

		Projeto produto = produtoService.findByCodBarras(codBarras);

		if (produto != null) {
			return new ResponseEntity<Projeto>(produto, HttpStatus.OK);
		} 
		return ResponseEntity.badRequest()
				.body(new MessageResponse("*** Produto não encontrado! *** "));

	}
	
	@GetMapping("/findAll")
	public ResponseEntity<List<Projeto>> findAll(){
		
		List<Projeto> produtos = produtoService.findAll();
		
		return new ResponseEntity<List<Projeto>>(produtos, HttpStatus.OK);
	}
	
	@GetMapping("/findAllAtivos")
	public ResponseEntity<List<Projeto>> findAllAtivos(){
		
		List<Projeto> produtos = produtoService.findAllByStatus("ATIVO");
		
		return new ResponseEntity<List<Projeto>>(produtos, HttpStatus.OK);
		
	}
	
	@GetMapping("/findAllCardapio")
	public ResponseEntity<List<Projeto>> findAllCardapio(){
		
		List<Projeto> produtos = produtoService.findAllByStatus("CARDAPIO");
		
		return new ResponseEntity<List<Projeto>>(produtos, HttpStatus.OK);
		
	}
	
	@PostMapping("/createSemFoto")
	public ResponseEntity<?> create(@ModelAttribute Projeto produto) {

		Projeto _produto = produtoService.create(produto);

		if (_produto == null) {
			return ResponseEntity.badRequest().body(
					new MessageResponse("Produto já cadastrado!"));
		}
		return ResponseEntity.ok()
				.body(new MessageResponse("Produto cadastrado com sucesso!"));
	}
	
	@PostMapping("/createComFoto")
	public ResponseEntity<?> createComFoto(
			@RequestParam(required = false) MultipartFile file,
			@ModelAttribute Projeto produto) {

		produtoService.createComFoto(file, produto);

		return ResponseEntity.ok()
				.body(new MessageResponse("Produto cadastrado com sucesso!"));
	}
	
	@PutMapping("/alterar/{id}")
	public ResponseEntity<?> alterar(@PathVariable long id,
			@RequestParam(required = false) MultipartFile file,
			@ModelAttribute Projeto produto) {

		produtoService.alterar(file, id, produto);

		return ResponseEntity.ok()
				.body(new MessageResponse("Produto alterado com sucesso!"));
	}
	
	@PutMapping("/addCardapio/{id}")
	public ResponseEntity<?> addCardapio(@PathVariable long id) {

		produtoService.addCardapio(id);

		return ResponseEntity.ok()
				.body(new MessageResponse("Produto adicionado ao cardápio com sucesso!"));
	}
	
	@PutMapping("/inativar/{id}")
	public ResponseEntity<Projeto> inativar(@PathVariable long id) {

		Projeto _produto = produtoService.inativar(id);

		return new ResponseEntity<Projeto>(_produto, HttpStatus.OK);
	}

	@PutMapping("/reativar/{id}")
	public ResponseEntity<Projeto> reativar(@PathVariable long id) {

		Projeto _produto = produtoService.reativar(id);

		return new ResponseEntity<Projeto>(_produto, HttpStatus.OK);
	}
	
}








