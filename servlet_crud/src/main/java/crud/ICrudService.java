package crud;

import java.util.ArrayList;

import model.*;

public interface ICrudService {

	public boolean inserimento(Utente utente);
	public Utente leggi(String cf);
	public ArrayList<Utente> leggi();
	public boolean modifica(Utente utente);
	public boolean elimina(String cf);
}
