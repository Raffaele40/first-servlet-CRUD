package crud;

import java.util.ArrayList;
import model.*;
import connector.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Crud implements ICrudService{

	@Override
	public boolean inserimento(Utente utente) {
		Connector connector = Connector.getInstance();
		Connection conn = connector.apriConnessione();
		String sql = "INSERT INTO utenti(nome, cognome, codice_fiscale, data_di_nascita, stipendio, genere) VALUES(?,?,?,?,?,?);";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, utente.getNome());
			ps.setString(2, utente.getCognome());
			ps.setString(3, utente.getCodice_fiscale());
			ps.setDate(4, utente.getData_di_nascita());
			ps.setDouble(5, utente.getStipendio());
			ps.setString(6, utente.getGenere());
			ps.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return false;
	}
	
	@Override
	public boolean modifica(Utente utente) {
		Connector connector = Connector.getInstance();
		Connection conn = connector.apriConnessione();
		String sql = "UPDATE utenti SET nome = ?, cognome = ?, codice_fiscale = ?, data_di_nascita = ?, stipendio = ?, genere = ? WHERE ID = ?";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, utente.getNome());
			ps.setString(2, utente.getCognome());
			ps.setString(3, utente.getCodice_fiscale());
			ps.setDate(4, utente.getData_di_nascita());
			ps.setDouble(5, utente.getStipendio());
			ps.setString(6, utente.getGenere());
			ps.setInt(7, utente.getId());
			ps.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return false;
	}

	@Override
	public boolean elimina(String id) {
		Connector connector = Connector.getInstance();
		Connection conn = connector.apriConnessione();
		String sql = "DELETE FROM utenti WHERE ID = ?;";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setInt(1, Integer.parseInt(id));
			ps.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}


	@Override
	public Utente leggi(String id) {
		Utente utente = new Utente();
		Connector connector = Connector.getInstance();
		Connection conn = connector.apriConnessione();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT * FROM utenti WHERE ID = ?;";
		
		try {
			ps = conn.prepareStatement(sql);
			ps.setInt(1, Integer.parseInt(id));
			rs = ps.executeQuery();
			if (rs.next()) {
				utente.setId(rs.getInt("ID"));
				utente.setNome(rs.getString("nome"));
				utente.setCognome(rs.getString("cognome"));
				utente.setCodice_fiscale(rs.getString("codice_fiscale"));
				utente.setData_di_nascita(rs.getDate("data_di_nascita"));
				utente.setStipendio(rs.getDouble("stipendio"));
				utente.setGenere(rs.getString("genere"));
			}	
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		return utente;
	}

	@Override
	public ArrayList<Utente> leggi() {
		ArrayList<Utente> utenti = new ArrayList<Utente>();
		Utente utente = null;
		Connector connector = Connector.getInstance();
		Connection conn = connector.apriConnessione();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT * FROM utenti;";
		try {
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while(rs.next()) {
				utente = new Utente();
				utente.setId(rs.getInt("ID"));
				utente.setNome(rs.getString("nome"));
				utente.setCognome(rs.getString("cognome"));
				utente.setCodice_fiscale(rs.getString("codice_fiscale"));
				utente.setData_di_nascita(rs.getDate("data_di_nascita"));
				utente.setStipendio(rs.getDouble("stipendio"));
				utente.setGenere(rs.getString("genere"));
				utenti.add(utente);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return utenti;
}

	
		
	
}
