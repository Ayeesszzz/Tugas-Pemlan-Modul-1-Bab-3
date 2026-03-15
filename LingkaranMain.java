public class LingkaranMain {

    public static void main(String[] args) {

        Lingkaran L = new Lingkaran(3);
        L.setTinggi(10);
        L.displayMessage();

        Lingkaran L2 = new Lingkaran(4, 10);
        L2.displayMessage();

        Lingkaran Lstring = new Lingkaran("6", "12");
        Lstring.displayMessage();
    }
}