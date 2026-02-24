package model;

public class ConstanteCalendrier {
    public enum Jour {
        LUNDI, MARDI, MERCREDI, JEUDI, VENDREDI, SAMEDI, DIMANCHE;

        public String ToString(){
            switch (this){
                case LUNDI: return "lundi";
                case MARDI: return "mardi";
                case MERCREDI: return "mercredi";
                case JEUDI: return "jeudi";
                case VENDREDI: return "vendredi";
                default: return "dimanche";
            }
        }
    }
    public enum Mois {
        JANVIER ("janvier") , FEVRIER ("février") , MARS ("mars") , AVRIL ("avril"),MAI ("mai"),JUIN ("juin"), JUILLET ("juillet"),AOUT("aout"),SEPTEMBRE ("septembre"),
        OCTOBRE ("octobre") ,   NOVEMBRE ("novembre") ,DECEMBRE ("décembre");
        private final String mois;
        private Mois(String mois) {
            this.mois = mois;
        }
        public String ToString(){
            return mois;
        }
    }

}
