<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,br.com.fatec.model.Solicitacao" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Solicitações cadastradas</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<main class="container wide">
    <header><span class="logo">Solicita+</span><span class="tag">Sistema acadêmico</span></header>
    <section class="panel">
        <div class="heading-row"><div><h1>Solicitações</h1><p class="subtitle">Registros enviados pelo formulário.</p></div><a class="button-link" href="formulario.jsp">+ Nova solicitação</a></div>
        <%
            List<Solicitacao> itens = (List<Solicitacao>) request.getAttribute("solicitacoes");
            if (itens == null || itens.isEmpty()) {
        %>
            <div class="empty">Ainda não há solicitações cadastradas.</div>
        <% } else { %>
            <div class="table-wrap"><table>
                <thead><tr><th>#</th><th>Solicitante</th><th>Título</th><th>Categoria</th><th>Prioridade</th><th>Status</th></tr></thead>
                <tbody>
                <% for (Solicitacao s : itens) { %>
                    <tr>
                        <td><%= s.getId() %></td>
                        <td><strong><%= s.getSolicitante().getNome() %></strong><small><%= s.getSolicitante().getEmail() %></small></td>
                        <td><%= s.getTitulo() %></td><td><%= s.getCategoria() %></td>
                        <td><span class="priority"><%= s.getPrioridade() %></span></td><td><span class="status"><%= s.getStatus() %></span></td>
                    </tr>
                <% } %>
                </tbody>
            </table></div>
        <% } %>
        <a class="link" href="formulario.jsp">← Voltar ao formulário</a>
    </section>
    <footer>Os dados permanecem disponíveis enquanto o servidor estiver em execução.</footer>
</main>
</body>
</html>
