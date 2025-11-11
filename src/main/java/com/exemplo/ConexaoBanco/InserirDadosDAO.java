package com.exemplo.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.exemplo.Classes.Aluno;

public class InserirDadosDAO implements AutoCloseable {

  public void inserirDados(Aluno aluno) throws SQLException {
    String sql = "INSERT INTO alunos (nome, data_nascimento, endereco, curso, turma, turno) VALUES (?,?,?,?,?,?);";

    try (Connection conn = new ConexaoMysql().getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);) {

      stmt.setString(1, aluno.getNome());
      stmt.setDate(2, aluno.getData_Nascimento());
      stmt.setString(3, aluno.getEndereco());
      stmt.setString(4, aluno.getCurso());
      stmt.setString(5, aluno.getTurma());
      stmt.setString(6, aluno.getTurno());

      stmt.executeUpdate();

    } catch (SQLException e) {
      throw new RuntimeException("Erro ao inserir os dados: " + e);
    }
  }

  public void close() throws Exception {

  }

}
