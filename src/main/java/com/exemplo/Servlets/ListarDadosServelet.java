package com.exemplo.Servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.exemplo.ConexaoBanco.ListarDadosDAO;
import com.exemplo.Classes.Aluno;

@WebServlet("/ListarDados")
public class ListarDadosServelet extends HttpServlet {

  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    request.setCharacterEncoding("UTF-8");
    response.setCharacterEncoding("UTF-8");
    response.setContentType("text/html;charset=UTF-8");

    try (ListarDadosDAO listarDadosDAO = new ListarDadosDAO();) {

      List<Aluno> lista = listarDadosDAO.listarDados();

      StringBuilder sb = new StringBuilder();

      for (Aluno aluno : lista) {
        String tr = ("<tr> <td>" + aluno.getId()
            + "</td> <td>" + aluno.getNome() + "</td> <td>"
            + aluno.getData_Nascimento() + "</td> <td>" + aluno.getEndereco() + "</td> <td>" + aluno.getCurso()
            + "</td> <td>" + aluno.getTurma() + "</td> <td>" + aluno.getTurno() + "</td>  </tr> ");

        sb.append(tr);
      }

      response.getWriter().write("<h2>ListarDados</h2><br> <hr>  <table border=" + 1 + ">");
      response.getWriter().write(sb.toString());
      response.getWriter().write("</table>");

    } catch (SQLException e) {
      response.getWriter().write(e.getMessage());
    } catch (Exception f) {
      response.getWriter().write(f.getMessage());
    }
  }
}
