public class Main {
    public static void main(String[] args) {

        De d1 = new De();
        De d2 = new De();
        De d3 = new De();

        d1.lancer();
        d2.lancer();
        d3.lancer();

        System.out.println("Dé 1 : " + d1.getValeur());
        System.out.println("Dé 2 : " + d2.getValeur());
        System.out.println("Dé 3 : " + d3.getValeur());

        // Test dé pipé
        De d = new De();

        System.out.println("Avant pipage :");
        for(int i = 0; i < 10; i++) {
            d.lancer();
            System.out.print(d.getValeur() + " ");
        }

        d.piper();

        System.out.println("\nAprès pipage :");
        for(int i = 0; i < 10; i++) {
            d.lancer();
            System.out.print(d.getValeur() + " ");
        }
    }
}