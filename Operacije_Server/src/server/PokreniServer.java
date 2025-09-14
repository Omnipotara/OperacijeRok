/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kontroler.Kontroler;

/**
 *
 * @author Omnix
 */
public class PokreniServer extends Thread {
    private static int broj_prijavljenih = 0;
    private boolean kraj = false;
    
    
    private final int PORT = 9000;
    Socket klijent;
    ObradiKlijentskiZahtev nit;
    
    

    @Override
    public void run() {
        try {
            ServerSocket server = new ServerSocket(PORT);
            System.out.println("Server uspesno pokrenut.");
            while(!kraj){
                  klijent = server.accept();
                  
                if(broj_prijavljenih >= Kontroler.getInstance().getLimit()){
                    
                    try {
                     klijent.close();   
                    } catch (SocketException e) {
                        System.out.println("Ne moze da se prijavi vise klijenata. Kys.");
                    }
                    
                } else {
                  
                    broj_prijavljenih++;
                    System.out.println("Klijent broj " + broj_prijavljenih  + " je povezan.");
            
                    nit = new ObradiKlijentskiZahtev(klijent);
                    
                    Kontroler.getInstance().dodajKlijenta(nit);
                    nit.start();   
                }
           
            }
            
            
            
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
}
