package com.exemplo.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.exemplo.Classes.Aluno;

public class ListarDadosDAO implements AutoCloseable {

  public List<Aluno> listarDados() throws SQLException {
    List<Aluno> alunos = new ArrayList<>();

    String sql = ("SELECT * FROM alunos;");

    try (Connection conn = new ConexaoMysql().getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet result = stmt.executeQuery();) {

      while (result.next()) {
        Aluno a = new Aluno();

        a.setId(result.getInt("id"));
        a.setNome(result.getString("nome"));
        a.setData_Nascimento(result.getDate("data_nascimento"));
        a.setEndereco(result.getString("endereco"));
        a.setCurso(result.getString("curso"));
        a.setTurma(result.getString("turma"));
        a.setTurno(result.getString("turno"));

        alunos.add(a);
      }
    } catch (SQLException e) {
      e.printStackTrace(System.out);
    }

    return alunos;
  }

  @Override
  public void close() throws Exception {
  }

}
