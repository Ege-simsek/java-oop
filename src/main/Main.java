package main;

import java.util.ArrayList;


public class Main {

    
    public static void main(String[] args) {
        
        Tasit a1 = new Araba("Kilitli Difarensiyel" , 4 , "Siyah" , 0 , " BMW A3");
        Tasit a2 = new Araba("Spor Egzoz" , 4 , "Beyaz" , 0 , "AUDI A4");
        Tasit b1 = new Bisiklet("Hafif Kadro" , 2 , "Kirmizi" , 0 , "Trek");
        Tasit b2 = new Bisiklet("Disk Fren" , 2 , "Mavi" , 0 , "Salcano");
        
        ArrayList<Tasit> tasitlar = new ArrayList<>();
        
        tasitlar.add(a1);
        tasitlar.add(a2);
        tasitlar.add(b1);
        tasitlar.add(b2);
        
        for(Tasit t : tasitlar) {
            t.BilgiGoster();
            t.Hizlan();
            t.Yavasla();
            
        }
    }
    
}
