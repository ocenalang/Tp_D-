public class De {

    private int num;
    private int nbFaces;
    private int valeur;
    private boolean pipe;

    public De() {
        this.num = 0;
        this.nbFaces = 6;
        this.pipe = false;
    }

    public De(int nbFaces) {
        this.num = 0;
        this.nbFaces = nbFaces;
        this.pipe = false;
    }

    public int getNum() {
        return num;
    }

    public int getNbFaces() {
        return nbFaces;
    }

    public int getValeur() {
        return valeur;
    }

    public void piper() {
        pipe = true;
    }

    public void lancer() {
        if (pipe) {
            int[] valeurs = {1, 2, 4};
            valeur = valeurs[(int)(Math.random() * 3)];
        } else {
            valeur = (int)(Math.random() * nbFaces) + 1;
        }
    }

    @Override
    public String toString() {
        return "Le dé " + num + " détient " + nbFaces + " faces";
    }
}