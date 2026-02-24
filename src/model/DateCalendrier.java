package model;

import java.util.Calendar;

public class DateCalendrier extends Date implements Comparable<Date>{
    private int chJourSemaine;

    public DateCalendrier(int parJour, int parMois, int parAnnee) {
        super(parJour, parMois, parAnnee);
        chJourSemaine = parJour;

    }

    public DateCalendrier(){
        super(0,0,0);
        int calendarMonth = Calendar.getInstance().get(Calendar.MONTH)+1;
        int calendarYear = Calendar.getInstance().get(Calendar.YEAR);
        int calendarDay = Calendar.getInstance().get(Calendar.DAY_OF_MONTH);
        int calendarDayOfWeek = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);


        chJour = calendarDay;
        chAnnee = calendarYear;
        chMois=calendarMonth;
        if(calendarDayOfWeek==Calendar.SUNDAY){
            chJourSemaine=7;
        }else {
            chJourSemaine=calendarDayOfWeek-1;
        }

    }

    @Override
    public DateCalendrier dateDuLendemain() {
        int annee = super.dateDuLendemain().chAnnee;
        int jour = super.dateDuLendemain().chJour;
        int mois = super.dateDuLendemain().chMois;
        return new DateCalendrier(jour,mois,annee);
    }
    @Override
    public Date dateDeLaVeille() {
        int mois =super.dateDeLaVeille().chMois;
        int jour = super.dateDeLaVeille().chJour;
        int annee =super.dateDeLaVeille().chAnnee;
        return new DateCalendrier(jour,mois,annee);
    }


    public  String ToString(){
        return chJour+"-"+chAnnee+"-"+chMois+"-" +chJourSemaine;
    }

}
