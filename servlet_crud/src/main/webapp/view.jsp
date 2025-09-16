<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="UTF-8">
<link rel="stylesheet" type="text/css" href="style.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap" rel="stylesheet">
<title>Visualizza utenti</title>
</head>
<body>
	<div class= "nav_div">
		<div class="home_div">
			<a href="index.html" class="nav_buttons" >Home</a>
		</div>
		<div class="div_separator"></div>
		<nav>
			<div>
				<a href="form.html" class="nav_buttons">Registrati</a>
			</div>
			<div>
				<a href="Main?scelta=2" class="nav_buttons">Tabella</a>
			</div>
		</nav>
	</div>
		<input type = "hidden" name = "scelta" value = "2">
	<table>
		<thead>
			<tr>
				<th>ID</th>
				<th>Nome</th>
				<th>Cognome</th>
				<th>Codice fiscale</th>
				<th>Data di nascita</th>
				<th>Stipendio</th>
				<th>Genere</th>
			</tr>
		</thead>
		<c:forEach var="utente" items = "${lista_utenti}">
			<tr>
				<td>${utente.id}</td>
				<td>${utente.nome}</td>
				<td>${utente.cognome}</td>
				<td>${utente.codice_fiscale}</td>
				<td>${utente.data_di_nascita}</td>
				<td>${utente.stipendio}</td>
				<td>${utente.genere}</td>
				<td><a href="Main?scelta=3&id=${utente.id}">Elimina</a></td>
				<td><a href="Main?scelta=4&id=${utente.id}">Modifica</a> </td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>