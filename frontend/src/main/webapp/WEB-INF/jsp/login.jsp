<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="sr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Prijava</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <div class="card shadow mx-auto" style="max-width:500px">
        <div class="card-body p-4">
            <h2>Prijava</h2>
            <label class="form-label">Uloga</label>
            <select id="role" class="form-select mb-3">
                <option value="kandidat">Kandidat</option>
                <option value="admin">Administrator</option>
            </select>
            <input id="username" class="form-control mb-3" placeholder="Korisničko ime">
            <input id="password" type="password" class="form-control mb-3" placeholder="Lozinka">
            <button class="btn btn-primary w-100" onclick="login()">Prijavi se</button>
            <div id="msg" class="text-danger mt-3"></div>
            <a href="${pageContext.request.contextPath}/registracija" class="d-block mt-3">Nemate nalog? Registrujte se</a>
        </div>
    </div>
</div>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
