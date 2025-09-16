<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
<link rel="stylesheet" type="text/css" href="style.css">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com">
<link href="https://fonts.googleapis.com/css2?family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap" rel="stylesheet">
<title>Modifica</title>
</head>
<body>
	<div class= "nav_div">
		<div class="home_div" style = "margin-top: 10px;">
			<a href="index.html" class="nav_buttons" >Home</a>
		</div>
	</div>
<!-- nome, cognome, cf, data di nascita, stipendio, genere (m/f/altro) -->
<div class = "container_form">
	<form action="Main">
		<input type = "hidden" name = "scelta" value = "5">
		<input type = "hidden" name = "ID" value = "${utente.id}">
		<br>
		<div class="container">
			<div class = "container_son">
				<br><br>
				<input placeholder="Nome" name="nome" type="text" value="${utente.nome}" required/>
			</div>
			<div class = "container_son">
				<br><br>
				<input placeholder="Cognome" name="cognome" type="text" value = "${utente.cognome}" required>
			</div>
			<div class = "container_son">
				<br><br>
				<input placeholder="Codice Fiscale" name="codice_fiscale" type="text" pattern="[A-Z0-9]{16}" value = "${utente.codice_fiscale}" required>
			</div>
			<div class = "container_son" style="flex-direction: column; align-items: center; justify-content: center;">
				<label class="form-label" style="font-size: 20px;">Data di Nascita</label> 
				<input name="data_di_nascita" type="date" value = "${utente.data_di_nascita}" required>
			</div>
			<div class = "container_son">
				<br><br>
				<input name="stipendio" type="number" step="0.01" placeholder="Stipendio" value = "${utente.stipendio}" required>
			</div>
			<div style="display:flex; flex-direction: column; align-items: center; justify-content: center;">
				<br><br>
				<div>
					<label class="form-label" style="font-size: 20px">Genere</label> <br> 
				</div>
				<div class="container_genders">
					<div class="genders">
						<input class="form-check-input" type="radio" name="genere" value="M" required><label class="form-check-label">Maschio</label>
					</div>
					<div class="genders">
						<input class="form-check-input" type="radio" name="genere" value="F" required><label class="form-check-label">Femmina</label>
					</div>
					<div class="genders">
						<input class="form-check-input" type="radio" name="genere" value="A" required><label class="form-check-label">Altro</label>
					</div>
				</div>
			</div>	
			<br><br>
			<div class = "buttons">
				<button type="reset" style="text-decoration: none; background-color: #c7eee6; border-color: #609e91; border-radius: 40px; color: #4c8077; padding: 5px; border-style: solid;">Cancella dati</button>
				<button type="submit" style="text-decoration: none; background-color: #c7eee6; border-color: #609e91; border-radius: 40px; color: #4c8077; padding: 5px; border-style: solid;">Invia dati</button>
			</div>
		</div>
	</form>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
</body>
</html>