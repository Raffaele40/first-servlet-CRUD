package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.util.ArrayList;

import connector.*;
import model.*;
import crud.*;

@WebServlet("/Main")
public class Main extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Crud c = new Crud();
		String id;
		Utente utente;
		
		String scelta = request.getParameter("scelta");
		if (scelta == null) {
			response.sendRedirect("index.html");
		}
		else {
			switch(scelta) {
			
			case "1":
				String nome = request.getParameter("nome");
				String cognome = request.getParameter("cognome");
				String cf = request.getParameter("codice_fiscale");
				Date dataDiNascita = Date.valueOf(request.getParameter("data_di_nascita"));
				double stipendio = Double.parseDouble(request.getParameter("stipendio"));
				String genere = request.getParameter("genere");
				
				utente = new Utente();
				utente.setNome(nome);
				utente.setCognome(cognome);
				utente.setCodice_fiscale(cf);
				utente.setData_di_nascita(dataDiNascita);
				utente.setStipendio(stipendio);
				utente.setGenere(genere);
				c.inserimento(utente);
				response.sendRedirect("index.html");
				break;
			
			case "2":
				ArrayList<Utente> utenti = c.leggi();
				//step 1:
				//impacchettare la lista in una scatola
				request.setAttribute("lista_utenti", utenti);
				
				//step 2:
				//chiamiamo il corriere (il dispatcher) e gli diciamo in quale pagina deve inviare il pacco
				request.getRequestDispatcher("view.jsp").forward(request, response);
				break;
				
			case "3":
				id = request.getParameter("id");
				c.elimina(id);
				response.sendRedirect("Main?scelta=2");
				break;
				
			case "4":
				id = request.getParameter("id");
				utente = c.leggi(id);
				request.setAttribute("utente", utente);
				request.getRequestDispatcher("form_modifica.jsp").forward(request, response);
				break;
				
			case "5":
				int id_mod = Integer.parseInt(request.getParameter("ID"));
				nome = request.getParameter("nome");
				cognome = request.getParameter("cognome");
				cf = request.getParameter("codice_fiscale");
				dataDiNascita = Date.valueOf(request.getParameter("data_di_nascita"));
				stipendio = Double.parseDouble(request.getParameter("stipendio"));
				genere = request.getParameter("genere");
				
				utente = new Utente();
				utente.setId(id_mod);
				utente.setNome(nome);
				utente.setCognome(cognome);
				utente.setCodice_fiscale(cf);
				utente.setData_di_nascita(dataDiNascita);
				utente.setStipendio(stipendio);
				utente.setGenere(genere);
				c.modifica(utente);
				response.sendRedirect("Main?scelta=2");
			}
			
		}
	}

}
