<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="sr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Kandidat</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <span class="navbar-brand">Moj panel</span>
        <button class="btn btn-light" onclick="logout('kandidat')">Odjava</button>
    </div>
</nav>
<main class="container py-4">
    <h2 id="welcome"></h2>
    <h3>Izaberite termine</h3>
    <div class="row" id="termini"></div>
    <h4 class="mt-3">Ukupna cena: <span id="ukupnaCena">0</span> RSD</h4>
    <button class="btn btn-success" onclick="createApplication()">Potvrdi prijavu</button>
    <hr>
    <h3>Moje prijave</h3>
    <div class="table-responsive">
        <table class="table">
            <thead><tr><th>ID</th><th>Datum</th><th>Cena</th><th>Status</th><th></th></tr></thead>
            <tbody id="prijave"></tbody>
        </table>
    </div>
</main>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
<script>candidatePage();</script>
</body>
</html>
