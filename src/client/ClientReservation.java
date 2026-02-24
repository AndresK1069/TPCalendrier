package client;

import model.Date;
import model.Horaire;
import model.PlageHoraire;
import model.Reservation;

public class ClientReservation {
    public static void main(String[] args) {
        Date date = new Date(5,2,2002);
        Horaire h = new Horaire(8,0);
        Horaire h1 = new Horaire(9,45);
        PlageHoraire plageHoraire = new PlageHoraire(h,h1);
        Reservation reservation = new Reservation(date , plageHoraire,"Musculation intensive");
        System.out.println(reservation);
    }
}
