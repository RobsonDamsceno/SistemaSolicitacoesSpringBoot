<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Nova solicitação</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<main class="container">
    <header><span class="logo">Solicita+</span><span class="tag">Sistema acadêmico</span></header>
    <section class="panel">
        <h1>Nova solicitação</h1>
        <p class="subtitle">Preencha os dados para registrar sua solicitação.</p>
        <% if (request.getAttribute("erro") != null) { %>
            <div class="alert"><%= request.getAttribute("erro") %></div>
        <% } %>
        <form action="solicitacoes" method="post">
            <div class="field"><label for="nome">Nome do solicitante</label><input id="nome" name="nome" required maxlength="80"></div>
            <div class="field"><label for="email">E-mail</label><input id="email" name="email" type="email" required maxlength="100"></div>
            <div class="field"><label for="titulo">Título da solicitação</label><input id="titulo" name="titulo" required maxlength="120"></div>
            <div class="two">
                <div class="field"><label for="categoria">Categoria</label>
                    <select id="categoria" name="categoria" required>
                        <option value="">Selecione</option><option>Suporte</option><option>Dúvida</option><option>Sugestão</option>
                    </select>
                </div>
                <div class="field"><label for="prioridade">Prioridade</label>
                    <select id="prioridade" name="prioridade" required>
                        <option value="">Selecione</option><option>Baixa</option><option>Média</option><option>Alta</option>
                    </select>
                </div>
            </div>
            <button type="submit">Cadastrar solicitação</button>
        </form>
        <a class="link" href="solicitacoes">Ver solicitações cadastradas →</a>
    </section>
    <footer>Exercício prático de Java Web • Servlet, JSP e JavaBeans</footer>
</main>
</body>
</html>
