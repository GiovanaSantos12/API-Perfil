package com.gigi.br.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.gigi.br.entities.Aluno;
import com.gigi.br.repositories.AlunoRepository;

@Service
public class AlunoService {
	@Value("${app.upload.dir}")
	private String uploadDir;
	
	private final AlunoRepository alunoRepository;
	
	@Autowired
	public AlunoService(AlunoRepository alunoRepository) {
		this.alunoRepository=alunoRepository;
	}
	
	public Aluno salvarAluno(Aluno aluno, MultipartFile foto) throws IOException {
		if(foto !=null && !foto.isEmpty()) {
			//criar num nome unico
			String nomeArquivo = System.currentTimeMillis() + " " + foto.getOriginalFilename();
			
			//definir o caminho correto do destino do arquivo
			Path caminho = Paths.get(uploadDir, nomeArquivo);
			
			//caso o diretorio não exista
			Files.createDirectories(Paths.get(uploadDir));
			
			//salvar o arquivo no destino
			Files.write(caminho, foto.getBytes());
			
			aluno.setFoto(nomeArquivo);
	    }
		return alunoRepository.save(aluno);
	
   }
	
	public byte[] carregarImagem(String nomeArquivo) throws IOException {
		
		Path caminho = Paths.get(uploadDir, nomeArquivo);
		
		if(!Files.exists(caminho)) {
			throw new RuntimeException("Imagem não localizada");
		}
		
		return Files.readAllBytes(caminho);
	}
	
	public Optional<Aluno> buscaPorId(Long id) {
		return alunoRepository.findById(id);
	}

	public List<Aluno>listarTodos(){
		return alunoRepository.findAll();
	}
	
	public void deletar(Long id) {
		Optional<Aluno> alunoOpt = alunoRepository.findById(id);
		
		if(alunoOpt.isPresent()) {
			Aluno aluno = alunoOpt.get();
			
			if(aluno.getFoto() != null) {
				Path caminho = Paths.get(uploadDir, aluno.getFoto());
				
				try {
					Files.deleteIfExists(caminho);
				}catch(IOException e) {
					e.printStackTrace(); //coloca um log sobre o erro	
				}
			}
		}
		
		alunoRepository.deleteById(id);
		
	}
	
}