package client;

import model.*;

import java.util.Arrays;

public class ClientPlanning {
    public static void main(String[] args) {

        Date date1 = new Date(5, 2, 2002);
        Date date2 = new Date(6, 2, 2002);
        Date date3 = new Date(7, 2, 2002);

        Horaire h1 = new Horaire(8, 0);
        Horaire h2 = new Horaire(9, 45);
        Horaire h3 = new Horaire(10, 0);
        Horaire h4 = new Horaire(11, 30);

        PlageHoraire plage1 = new PlageHoraire(h1, h2);
        PlageHoraire plage3 = new PlageHoraire(h3, h4);

        Reservation r1 = new Reservation(date1, plage1, "Musculation intensive");
        Reservation r3 = new Reservation(date2, plage1, "Yoga");
        Reservation r4 = new Reservation(date3, plage3, "CrossFit");



        Planning planning = new Planning();

        planning.ajouterReservation(r1);
        planning.ajouterReservation(r3);
        planning.ajouterReservation(r4);

        Reservation [] test = new Reservation[3];
        test[1] = r1;
        test[0] = r3;
        test[2] = r4;
        Arrays.stream(test).sorted().forEach(System.out::println);
        System.out.println(planning.getReservations(date1));
        System.out.println(planning.plusAncienneReservation(0,2));


        System.out.println(planning);
    }
}
