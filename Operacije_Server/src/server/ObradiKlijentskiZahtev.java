/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import kontroler.Kontroler;
import model.Izraz;
import model.Korisnik;
import operacije.Operacije;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Omnix
 */
public class ObradiKlijentskiZahtev extends Thread {
    private String korisnickoIme;
    private Socket s;

    public ObradiKlijentskiZahtev() {
    }

    public ObradiKlijentskiZahtev(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {
        
        while(true){
        KlijentskiZahtev kz = primiZahtev();
        ServerskiOdgovor so = new ServerskiOdgovor();
       
        
        switch (kz.getOperacija()) {
            case Operacije.LOGIN:
                korisnickoIme = ((Korisnik )kz.getParam()).getUsername();
                int limit = Kontroler.getInstance().getLimit();
                int brTrPrijavljenih = Kontroler.getInstance().getListaKlijenata().size();
                if(brTrPrijavljenih > limit) {
                    
                } else {
                int brojPonavljanja = 0;
                List <ObradiKlijentskiZahtev> klijenti = Kontroler.getInstance().getListaKlijenata();
                for(ObradiKlijentskiZahtev k : klijenti){
                    if(k.getKorisnickoIme().equals(((Korisnik) kz.getParam()).getUsername() )){
                      brojPonavljanja++;
                    }
                }
                if(brojPonavljanja > 1){
                Kontroler.getInstance().obrisiPoslednjegKlijenta();
                so.setOdgovor(false);    
                } else {
                so.setOdgovor(true);    
                }
                                        
                }
                
                
               break;
            case Operacije.IZVRSI_OPERACIJU:
                double operand1 = ((Izraz)kz.getParam()).getOperand1();
                double operand2 = ((Izraz)kz.getParam()).getOperand2();
                String operacija = ((Izraz)kz.getParam()).getOperacija();
                
                switch (operacija) {
            case "+":
               so.setOdgovor(operand1+operand2);
                break;
            case "-":
               so.setOdgovor(operand1-operand2);
                break;
            case "*":
               so.setOdgovor(operand1*operand2);
                break;
            case "/":
                if(operand2 == 0){
                    so.setOdgovor(null);
                    break;
                }
               so.setOdgovor(operand1/operand2);
                break;
            case "stepen":
                
               so.setOdgovor(Math.pow(operand1, operand2));
                break;
            case "koren":
                if(operand2 <= 0){
                    so.setOdgovor(null);
                    break;
                }
               so.setOdgovor(Math.pow(operand1, (1/operand2)));
                break;
            default:
                so.setOdgovor(null);
        }
                
                break;
                case Operacije.LOGOUT:
                    Korisnik k = (Korisnik) kz.getParam();
                    String korisnickoIme = k.getUsername();
                    Kontroler.getInstance().obrisiKlijenta(korisnickoIme);
                    System.out.println("Korisnik je odjavljen.");
                    return;
            default:
                throw new AssertionError();
        }
        
        vratiOdgovor(so);    
        }
        
    }
    
    
    

    public Socket getS() {
        return s;
    }

    public void setS(Socket s) {
        this.s = s;
    }

    private KlijentskiZahtev primiZahtev() {
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            KlijentskiZahtev kz = (KlijentskiZahtev) ois.readObject();
            return kz;
            
        } catch (IOException ex) {
            Logger.getLogger(ObradiKlijentskiZahtev.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ObradiKlijentskiZahtev.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    private void vratiOdgovor(ServerskiOdgovor so) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradiKlijentskiZahtev.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }
    
    
    
}
