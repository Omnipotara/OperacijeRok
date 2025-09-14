/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.Scanner;
import kontroler.Kontroler;
import server.PokreniServer;

/**
 *
 * @author Omnix
 */
public class ServerskaKonzola {
    public static void main(String[] args) {
        int limit = 0;
        Scanner s = new Scanner(System.in);
        System.out.println("Unesite max. broj korisnika: ");
        limit = s.nextInt();
        
        Kontroler.getInstance().setLimit(limit);
        PokreniServer ps = new PokreniServer();
        ps.start();
    }
}
