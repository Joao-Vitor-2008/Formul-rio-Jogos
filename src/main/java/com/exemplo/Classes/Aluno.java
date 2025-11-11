package com.exemplo.Classes;

import java.sql.Date;

public class Aluno {

  private int id;
  private String nome;
  private Date data_nascimento;
  private String endereco;
  private String curso;
  private String turma;
  private String turno;

  public void setId(int id) {
    this.id = id;
  }

  public int getId() {
    return id;
  }

  public void setTurma(String turma) {
    this.turma = turma;
  }

  public String getTurma() {
    return turma;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getNome() {
    return nome;
  }

  public void setData_Nascimento(Date data_nascimento) {
    this.data_nascimento = data_nascimento;
  }

  public Date getData_Nascimento() {
    return data_nascimento;
  }

  public void setEndereco(String endereco) {
    this.endereco = endereco;
  }

  public String getEndereco() {
    return endereco;
  }

  public void setCurso(String curso) {
    this.curso = curso;
  }

  public String getCurso() {
    return curso;
  }

  public void setTurno(String turno) {
    this.turno = turno;
  }

  public String getTurno() {
    return turno;
  }
}
