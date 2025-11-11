package com.exemplo.Servlets;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.exemplo.Classes.Aluno;
import com.exemplo.ConexaoBanco.InserirDadosDAO;

@WebServlet("/EnviarDados")
public class FormularioServlet extends HttpServlet {

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse resp) throws IOException {
    resp.setContentType("application/json");
    resp.getWriter().write("{\"status\":\"use POST para enviar dados\"}");
  }

  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

    request.setCharacterEncoding("UTF-8");
    response.setCharacterEncoding("UTF-8");
    response.setContentType("text/html; charset=UTF-8");

    Aluno a = new Aluno();

    a.setNome(request.getParameter("nome"));
    a.setData_Nascimento(Date.valueOf(request.getParameter("data_nascimento")));
    a.setEndereco(request.getParameter("endereco"));
    a.setCurso(request.getParameter("curso"));
    a.setTurma(request.getParameter("turma"));
    a.setTurno(request.getParameter("turno"));

    try (InserirDadosDAO inserirDados = new InserirDadosDAO()) {
      inserirDados.inserirDados(a);
    } catch (SQLException e) {
      response.getWriter().println(e.getMessage());
    } catch (Exception f) {
      response.getWriter().println(f.getMessage());
    }

    response.getWriter().write("<h2>Dados Inseridos</h3>");
    response.getWriter().write("<a href=" + "/FormularioJogos/index.html" + ">Cadastrar</a>");
    response.getWriter().write("<a href=" + "/FormularioJogos/ListarDados" + ">Listar Alunos</a>");
  }
}
