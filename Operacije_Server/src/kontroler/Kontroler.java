/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import java.util.ArrayList;
import java.util.List;
import model.Korisnik;
import server.ObradiKlijentskiZahtev;

/**
 *
 * @author Omnix
 */
public class Kontroler {
    private static Kontroler instance;
    List<ObradiKlijentskiZahtev> listaKlijenata = new ArrayList<>();
    List<String> listaImena = new ArrayList<>();
    private int limit = 0;
    
    public static Kontroler getInstance(){
        if(instance == null){
            instance = new Kontroler();
        }
        return instance;
    }

    public Kontroler() {
    }

    public void dodajKlijenta(ObradiKlijentskiZahtev nit) {
        listaKlijenata.add(nit);
    }

    public List<ObradiKlijentskiZahtev> getListaKlijenata() {
        return listaKlijenata;
    }

    public void setListaKlijenata(List<ObradiKlijentskiZahtev> listaKlijenata) {
        this.listaKlijenata = listaKlijenata;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean proveriKlijenta(Korisnik korisnik) {
     if(listaImena.contains(korisnik.getUsername())){
         return false;
     }
     listaImena.add(korisnik.getUsername());
     return true;        
    }

    public void obrisiPoslednjegKlijenta() {
        listaKlijenata.remove(listaKlijenata.size() - 1);
    }

    public void obrisiKlijenta(String korisnickoIme) {
        for(ObradiKlijentskiZahtev k : listaKlijenata ){
            if(k.getKorisnickoIme().equals(korisnickoIme)){
                listaKlijenata.remove(k);
                return;
            }
        }
    }
    
    
    
}
