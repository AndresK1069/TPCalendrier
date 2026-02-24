package model;

import java.util.Scanner;

public class Date {
    protected int chJour;
    protected int chMois;
    protected int chAnnee;

    public Date(int parJour, int parMois, int parAnnee) {
        this.chJour = parJour;
        this.chMois = parMois;
        this.chAnnee = parAnnee;
    }

    public Date(int parAnnee){
        this.chJour = 1;
        this.chMois = 1;
        this.chAnnee = parAnnee;
    }

    public static boolean estBissextiles(int parAnne){
        if ((parAnne % 4 == 0 && parAnne % 100 != 0 )|| (parAnne % 400 == 0)){
            return true;
        }
        return false;
    }

    public static int dernierJour(int parMois, int parAnnee) {
        switch (parMois) {
            case 4:
            case 9:
            case 11:
                return 30;

            case 2:
                if (estBissextiles(parAnnee)) {
                    return 29;
                }else {
                    return 28;
                }
            default:
                return 31;
        }
    }

    public static Date lireDate(){
        System.out.println("Entrez un jour");
        Scanner sc = new Scanner(System.in);
        int jour = sc.nextInt();

        System.out.println("Entrez un mois");
        Scanner sc1 = new Scanner(System.in);
        int mois = sc1.nextInt();

        System.out.println("Entrez un mois");
        Scanner sc2 = new Scanner(System.in);
        int annee = sc2.nextInt();

        return new Date(jour, mois, annee);
    }

    public static boolean estValide(int parJour, int parMois, int parAnnee) {
        if (0<parJour && parJour<=dernierJour(parMois,parAnnee) && 0<parMois &&parMois<=12 && parAnnee>=1583) {
            return true;
        }
        return false;
    }

    public int compareTo(Date parDate){
        if (this.chAnnee < parDate.chAnnee || (this.chAnnee == parDate.chAnnee && this.chMois < parDate.chMois) || (this.chAnnee == parDate.chAnnee && this.chMois == parDate.chMois && this.chJour < parDate.chJour)){
            return -1;
        }
        if (this.chJour == parDate.chJour && this.chMois == parDate.chMois && this.chAnnee == parDate.chAnnee){
            return 0;
        }
        return 1;
    }

    public Date dateDuLendemain() {
        int tmpJour = chJour + 1;
        int tmpMois = chMois;
        int tmpAnnee = chAnnee;

        if (tmpJour > dernierJour(tmpMois, tmpAnnee)) {
            tmpJour = 1;
            tmpMois++;
            if (tmpMois > 12) {
                tmpMois = 1;
                tmpAnnee++;
            }
        }

        return new Date(tmpJour, tmpMois, tmpAnnee);
    }

    public Date dateDeLaVeille() {
        int tmpJour = chJour - 1;
        int tmpMois = chMois;
        int tmpAnnee = chAnnee;

        if (tmpJour < 1) {
            tmpMois -= 1;
            if (tmpMois < 1) {
                tmpMois = 12;
                tmpAnnee -= 1;
            }
            int ancienMois = chMois;
            chMois = tmpMois;
            tmpJour = dernierJour(tmpMois, tmpAnnee);
            chMois = ancienMois;
        }
        return new Date(tmpJour, tmpMois, tmpAnnee);
    }

    public int getChJour() {
        return chJour;
    }
    public int getChMois() {
        return chMois;
    }
    public int getChAnnee() {
        return chAnnee;
    }

    public String toString() {
        return chJour + "-" + chMois + "-" + chAnnee;
    }

}
