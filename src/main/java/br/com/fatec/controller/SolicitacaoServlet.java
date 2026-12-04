package br.com.fatec.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.fatec.exception.ValidacaoException;
import br.com.fatec.model.Solicitacao;
import br.com.fatec.model.Solicitante;
import br.com.fatec.service.SolicitacaoService;

@WebServlet("/solicitacoes")
public class SolicitacaoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final SolicitacaoService service = new SolicitacaoService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("solicitacoes", service.listar());
        request.getRequestDispatcher("/lista.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            Solicitante solicitante = new Solicitante(
                request.getParameter("nome"), request.getParameter("email"));
            Solicitacao solicitacao = new Solicitacao();
            solicitacao.setSolicitante(solicitante);
            solicitacao.setTitulo(request.getParameter("titulo"));
            solicitacao.setCategoria(request.getParameter("categoria"));
            solicitacao.setPrioridade(request.getParameter("prioridade"));

            service.cadastrar(solicitacao);
            response.sendRedirect(request.getContextPath() + "/solicitacoes");
        } catch (ValidacaoException e) {
            request.setAttribute("erro", e.getMessage());
            request.getRequestDispatcher("/formulario.jsp").forward(request, response);
        } catch (RuntimeException e) {
            request.setAttribute("erro", "Não foi possível processar a solicitação. Confira os dados.");
            request.getRequestDispatcher("/formulario.jsp").forward(request, response);
        }
    }
}
