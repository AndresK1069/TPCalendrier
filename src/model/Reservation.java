package model;

public class Reservation implements Comparable<Reservation>{
    private Date chDate;
    private PlageHoraire chPlageHoraire;
    private String chInntitule;

    public Reservation(Date parDate, PlageHoraire parPlagHoraire , String parIntitule) {
        this.chDate = parDate;
        this.chPlageHoraire = parPlagHoraire;
        this.chInntitule = parIntitule;
    }

    public boolean estValide() {
        if(this.chPlageHoraire.estValide() && Date.estValide(this.chDate.getChJour(),this.chDate.getChMois(),this.chDate.getChAnnee())
                && chPlageHoraire.estValide()){
            return true;
        }
        return false;
    }

    public int compareTo(Reservation reservation) {
        if ((chDate.compareTo(reservation.chDate)) == -1 ) {
            return -1;
        }else if ((chDate.compareTo(reservation.chDate)) == 1) {
            return 1;
        }

        if ((chDate.compareTo(reservation.chDate ) == 0  && (chPlageHoraire.compareTo(reservation.chPlageHoraire)== 0)) ) {
            return 0;
        }
        if (  (chDate.compareTo(reservation.chDate) == 0) && (chPlageHoraire.compareTo(reservation.chPlageHoraire) == -1   ))
        {
            return -1;
        }
        if  ( (chDate.compareTo(reservation.chDate) == 0) && (chPlageHoraire.compareTo(reservation.chPlageHoraire) == 1   ))
        {
            return 1;
        }
        throw new IllegalStateException("BS");
    }

    public Date getChDate() {
        return chDate;
    }
    public String toString(){
        return chInntitule + " " + chDate + " " + chPlageHoraire;
    }
}

