package com.gigi.br.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_aluno")
public class Aluno {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String nome;
	private Integer idade;
	private String genero;
	private String email;
	private String telefone;
	
	private String cidade;
	private String estado;
	private String pais;
	private String endereco;
	private String cep;

	private LocalDate dataNascimento;

	private String curso;
	private String periodo;

	private Boolean ativo;

	private double notaMedia;
	private Integer frequencia;

	private String filmeFavorito;
	private String serieFavorita;
	private String corFavorita;
	private String comidaFavorita;
	private String animalFavorito;
	private String musicaFavorita;

	private Integer numeroFavorito;

	private String gitHub;
	private String linkedin;

	private String foto;

	public Aluno() {
	}

	public Aluno(Long id, String nome, Integer idade, String genero, String email, String telefone, String cidade, 
			String estado, String pais, String endereco, String cep,  LocalDate dataNascimento, String curso, 
			String periodo, boolean ativo, double notaMedia, Integer frequencia, String filmeFavorito, String serieFavorita,
			String corFavorita, String comidaFavorita, String animalFavorito, String musicaFavorita, Integer numeroFavorito, 
			String gitHub, String linkedin) {
		super();
		this.id = id;
		this.nome = nome;
		this.idade = idade;
		this.genero = genero;
		this.email = email;
		this.telefone = telefone;
		this.cidade = cidade;
		this.estado = estado;
		this.pais = pais;
		this.endereco = endereco;
		this.cep = cep;
		this.dataNascimento = dataNascimento;
		this.curso = curso;
		this.periodo = periodo;
		this.ativo = ativo;
		this.notaMedia = notaMedia;
		this.frequencia = frequencia;
		this.filmeFavorito = filmeFavorito;
		this.serieFavorita = serieFavorita;
		this.corFavorita = corFavorita;
		this.comidaFavorita = comidaFavorita;
		this.animalFavorito = animalFavorito;
		this.musicaFavorita = musicaFavorita;
		this.numeroFavorito = numeroFavorito;
		this.gitHub = gitHub;
		this.linkedin = linkedin;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public double getNotaMedia() {
		return notaMedia;
	}

	public void setNotaMedia(double notaMedia) {
		this.notaMedia = notaMedia;
	}

	public Integer getFrequencia() {
		return frequencia;
	}

	public void setFrequencia(Integer frequencia) {
		this.frequencia = frequencia;
	}

	public String getFilmeFavorito() {
		return filmeFavorito;
	}

	public void setFilmeFavorito(String filmeFavorito) {
		this.filmeFavorito = filmeFavorito;
	}

	public String getSerieFavorita() {
		return serieFavorita;
	}

	public void setSerieFavorita(String serieFavorita) {
		this.serieFavorita = serieFavorita;
	}

	public String getCorFavorita() {
		return corFavorita;
	}

	public void setCorFavorita(String corFavorita) {
		this.corFavorita = corFavorita;
	}

	public String getComidaFavorita() {
		return comidaFavorita;
	}

	public void setComidaFavorita(String comidaFavorita) {
		this.comidaFavorita = comidaFavorita;
	}

	public String getAnimalFavorito() {
		return animalFavorito;
	}

	public void setAnimalFavorito(String animalFavorito) {
		this.animalFavorito = animalFavorito;
	}

	public String getMusicaFavorita() {
		return musicaFavorita;
	}

	public void setMusicaFavorita(String musicaFavorita) {
		this.musicaFavorita = musicaFavorita;
	}

	public Integer getNumeroFavorito() {
		return numeroFavorito;
	}

	public void setNumeroFavorito(Integer numeroFavorito) {
		this.numeroFavorito = numeroFavorito;
	}

	public String getGitHub() {
		return gitHub;
	}

	public void setGitHub(String gitHub) {
		this.gitHub = gitHub;
	}

	public String getLinkedin() {
		return linkedin;
	}

	public void setLinkedin(String linkedin) {
		this.linkedin = linkedin;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}
	
	

	}