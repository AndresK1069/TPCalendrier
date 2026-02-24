package model;

public class PlageHoraire {
    public final static int chDureeMin = 30;
    public Horaire chHoraireDeDebut;
    public Horaire chHoraireDeFin;


    public PlageHoraire(Horaire parHoraireDeDebut , Horaire parHoraireDeFin){
        this.chHoraireDeDebut = parHoraireDeDebut;
        this.chHoraireDeFin = parHoraireDeFin;
    }

    public Horaire dureeMin( ){
        if(estValide()){
            return Horaire.toHeure(chHoraireDeFin.toMinutes() - chHoraireDeDebut.toMinutes());
        }
        return null;
    }

    public boolean estValide() {
        return chHoraireDeFin.toMinutes() >= chHoraireDeDebut.toMinutes()
                && (chHoraireDeFin.toMinutes() - chHoraireDeDebut.toMinutes()) >= chDureeMin;
    }


    public int compareTo(PlageHoraire p) {
        if (p.estValide()) {
            if (chHoraireDeDebut.toMinutes() > p.chHoraireDeDebut.toMinutes() && chHoraireDeFin.toMinutes() == p.chHoraireDeFin.toMinutes()
                    || chHoraireDeDebut.toMinutes() == p.chHoraireDeDebut.toMinutes() && chHoraireDeFin.toMinutes() > p.chHoraireDeFin.toMinutes()
                    || chHoraireDeDebut.toMinutes() > p.chHoraireDeDebut.toMinutes() && chHoraireDeFin.toMinutes() > p.chHoraireDeFin.toMinutes()) {
                return 1;
            }
            if (chHoraireDeDebut.toMinutes() < p.chHoraireDeDebut.toMinutes() && chHoraireDeFin.toMinutes() == p.chHoraireDeFin.toMinutes()
                    || chHoraireDeDebut.toMinutes() == p.chHoraireDeDebut.toMinutes() && chHoraireDeFin.toMinutes() < p.chHoraireDeFin.toMinutes()
                    || chHoraireDeDebut.toMinutes() < p.chHoraireDeDebut.toMinutes() && chHoraireDeFin.toMinutes() < p.chHoraireDeFin.toMinutes()) {
                return -1;
            }
            if (chHoraireDeDebut.toMinutes() != p.chHoraireDeDebut.toMinutes()) {
                return chHoraireDeDebut.toMinutes() > p.chHoraireDeDebut.toMinutes() ? 1 : -1;
            }
            if (chHoraireDeFin.toMinutes() != p.chHoraireDeFin.toMinutes()) {
                return chHoraireDeFin.toMinutes() > p.chHoraireDeFin.toMinutes() ? 1 : -1;
            }
            return 0;
        }
        throw new IllegalStateException("BS");

    }

    public String toString(){
        return chHoraireDeDebut + "-" + chHoraireDeFin + " "+ "durée :" + dureeMin();
    }

}
