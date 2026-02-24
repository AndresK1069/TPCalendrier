package client;

import model.Horaire;
import model.PlageHoraire;

public class ClientPlageHoraire {
    public static void main(String[] args) {
        Horaire h = new Horaire(7,30);
        Horaire h1 = new Horaire(8,0);

        PlageHoraire p = new PlageHoraire(h,h1);

        System.out.println(p);

    }
}
