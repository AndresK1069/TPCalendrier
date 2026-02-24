package model;

public class Horaire {
    private int chHeure;
    private int chQuartHeure;

    public Horaire(int chHeure, int chQuartHeure) {
        this.chHeure = chHeure;
        this.chQuartHeure = chQuartHeure;
    }

    public int toMinutes() {
        return chHeure * 60 + chQuartHeure;
    }

    public static Horaire toHeure(int m){
        int heure = m / 60;
        int minutes = m % 60;
        return new Horaire(heure,minutes);
    }

    public int getHeure(){
        return chHeure;
    }

    public int getQuartHeure(){
        return chQuartHeure;
    }
    public void setHeure(int parHeure){
        this.chHeure = parHeure;
    }

    public void setQuartHeure(int parQuartHeure){
        this.chQuartHeure = parQuartHeure;
    }

    public String toString(){
        return chHeure + "h" + chQuartHeure;
    }

}
