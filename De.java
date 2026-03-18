public class De {

    int valeur;
    boolean pipe;


    public De() {
        pipe = false;
    }


    public void lancer() {
        if (pipe) {

            int[] choix = {1, 2, 4};
            int index = (int)(Math.random() * 3);
            valeur = choix[index];
        } else {

            valeur = (int)(Math.random() * 6) + 1;
        }
    }


    public int getValeur() {
        return valeur;
    }


    public void piper() {
        pipe = true;
    }
}}
}
