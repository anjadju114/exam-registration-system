<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="sr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>FON - Probni prijemni</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">FON Probni prijemni</a>
        <div>
            <a class="btn btn-light me-2" href="${pageContext.request.contextPath}/login">Prijava</a>
            <a class="btn btn-outline-light" href="${pageContext.request.contextPath}/registracija">Registracija</a>
        </div>
    </div>
</nav>
<main class="container py-5">
    <div class="p-5 mb-4 bg-light rounded-3">
        <h1>Probni prijemni ispit</h1>
        <p class="lead">Elektronska prijava kandidata za probne prijemne ispite.</p>
    </div>
    <h2 class="mb-3">Raspoloživi termini</h2>
    <div class="row" id="termini"></div>
</main>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
<script>loadPublicTermini();</script>
</body>
</html>
