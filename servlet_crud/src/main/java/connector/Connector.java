package connector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


//Classe singleton: 
public final class Connector {
	
	private final String URLDB = "jdbc:mysql://localhost:3306/servlet_db";
	private final String USERDBMS = "root";
	private final String PASSDBMS = "root";
	private final String DRIVER = "com.mysql.cj.jdbc.Driver"; // driver che stabilisce il "dialetto" del dbms che stiamo usando
	
	// l' oggetto connection proviene dalla libreria jdbc (java database connectivity).
	// quest'oggetto viene inizializzato con le credenziali di cui sopra.
	// l' oggetto connection non solo è indice che la connessione è avvenuta ma ti permette di inizializzare l'oggetto PreparedStatement;
	// quest'ultimo compila ed esegue un comando SQL.
	// il PreparedStatement a sua volta inizializza l'oggetto ResultSet che permette di recuperare i dati ottenuti da una select.
	// Connection, PreparedStatement e RestultSet sono oggetti della libreria jdbc che abbiamo fin da subito dalla jre (libreria di base di java).
	private Connection conn = null;
	
	
	//metodo che ti ritorna null se non viene trovato il database o se le credenziali sono errate
	public Connection apriConnessione() {
		try {
			Class.forName(DRIVER);
			conn = DriverManager.getConnection(URLDB, USERDBMS, PASSDBMS);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
	
	// REGOLE DEL PATTERN "SINGLETON"
	
	// regola 2:
	private static Connector instance = null;
	
	//final class= immutabile oovero che la classe non può essere estesa
	//final metodo =  il metodo non può avere override
	//final attributo / variabile = l'attributo diventa una costante e non potrà essere sovrascritto/cambiato
	//private final
	
	// regola 1:
	private Connector() {
		
	}
	
	// regola 3:
	public static Connector getInstance() {
		if(instance == null) {
			instance = new Connector();
		}
		return instance;
	}
	
	// regola 4:
}
