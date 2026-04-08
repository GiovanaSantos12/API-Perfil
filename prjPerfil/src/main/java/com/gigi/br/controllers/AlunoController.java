package com.gigi.br.controllers;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.gigi.br.entities.Aluno;
import com.gigi.br.services.AlunoService;

@RestController
@RequestMapping("/aluno")
public class AlunoController {
	
	private AlunoService alunoService;
	
	@PostMapping
	public ResponseEntity<Aluno>criarAluno
	       (@RequestPart("aluno") Aluno aluno, 
	       @RequestPart(value="foto", required=false)MultipartFile foto) throws IOException {
	  
		Aluno alunosalvo = alunoService.salvarAluno(aluno, foto);
	
		return ResponseEntity.status(201).body(alunosalvo);	
	}
	
	@GetMapping
	public List<Aluno> listarTodos(){
		return alunoService.listarTodos();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
		Optional<Aluno> aluno = alunoService.buscaPorId(id);
		
		return aluno.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		alunoService.deletar(id);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/foto/{nomeArquivo}")
	public ResponseEntity<byte[]> buscarImagem(@PathVariable String nomeArquivo) throws IOException {
		byte[] imagem = alunoService.carregarImagem(nomeArquivo);
		
		String tipo = Files.probeContentType(Paths.get("C:/imgPerfil", nomeArquivo));
		
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_TYPE,
				tipo != null ? tipo : MediaType.IMAGE_JPEG_VALUE)
			    .body(imagem);
	}
	
	
}
