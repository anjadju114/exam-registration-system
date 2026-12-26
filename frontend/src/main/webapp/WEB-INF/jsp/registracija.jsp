<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="sr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Registracija</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <div class="card shadow mx-auto" style="max-width:700px">
        <div class="card-body p-4">
            <h2>Registracija kandidata</h2>
            <div class="row g-3">
                <div class="col-md-6"><input id="ime" class="form-control" placeholder="Ime"></div>
                <div class="col-md-6"><input id="prezime" class="form-control" placeholder="Prezime"></div>
                <div class="col-md-6"><input id="email" class="form-control" placeholder="Email"></div>
                <div class="col-md-6"><input id="korisnickoIme" class="form-control" placeholder="Korisničko ime"></div>
                <div class="col-md-6"><input id="lozinka" type="password" class="form-control" placeholder="Lozinka"></div>
            </div>
            <button class="btn btn-primary mt-4" onclick="registerUser()">Registruj se</button>
            <div id="msg" class="mt-3"></div>
        </div>
    </div>
</div>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
