package model;

public class Planning {
    private static final int TAILLE_TAB = 10;
    private Reservation [] chReservation;


    public Planning() {
        this.chReservation = new Reservation[TAILLE_TAB];
    }

    public Reservation getReservation(Date parDate) {
        for (int i = 0; i < TAILLE_TAB; i++) {
            if (chReservation[i].getChDate().equals(parDate) ) {
                return chReservation[i];
            }
        }
        return null;
    }

    public Reservation [] getReservations(Date parDate) {
        Reservation [] r = new Reservation[TAILLE_TAB];
        int count = 0;
        for (int i = 0; i < TAILLE_TAB; i++) {
            if (chReservation[i].getChDate().equals(parDate)) {
                count++;
                r[count] = chReservation[i];
                return r;
            }
        }
        return null;
    }

    public int plusAncienneReservation(int debut, int fin) {
        if (debut < 0 || fin > TAILLE_TAB || debut >= fin) {
            throw new IllegalArgumentException("Paramètres début/fin non valides");
        }
        int indexPlusAncienne = -1;
        Reservation plusAncienne = null;
        for (int i = debut; i < fin; i++) {
            Reservation courante = chReservation[i];
            if (courante == null) {
                continue;
            }
            if (plusAncienne == null || courante.compareTo(plusAncienne) < 0) {
                plusAncienne = courante;
                indexPlusAncienne = i;
            }
        }
        if (indexPlusAncienne == -1) {
            throw new IllegalStateException("Aucune réservation dans l’intervalle");
        }
        return indexPlusAncienne;
    }

    public void ajouterReservation(Reservation parReservation) {
        if (parReservation.estValide()) {
            for (int i = 0; i < TAILLE_TAB; i++) {
                if (chReservation[i] != null && chReservation[i].compareTo(parReservation) == 0) {
                    throw new IllegalStateException("Reservation deja ajouter");
                }
            }
            for (int i = 0; i < TAILLE_TAB; i++) {
                if (chReservation[i] == null) {
                    chReservation[i] = parReservation;
                    break;
                }
            }
        }
    }

    public void triPlannig(Planning planning) {
        for (int i = 0; i < TAILLE_TAB-1; i++) {
            var x= planning.plusAncienneReservation(i, TAILLE_TAB-1);
            Reservation reservation = chReservation[i];
            chReservation[i] = chReservation[x];
            chReservation[x] = reservation;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < TAILLE_TAB; i++) {
            if (chReservation[i] != null) {
                sb.append("\n");
                sb.append(chReservation[i].toString());
            }
        }
        return sb.toString();
    }

}
