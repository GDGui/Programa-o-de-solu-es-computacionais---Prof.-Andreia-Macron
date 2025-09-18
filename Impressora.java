public class Impressora {

    // 1.1 um único float
    public void exibir(float f) {
        System.out.println(f);
    }

    // 1.2 dois floats
    public void exibir(float f1, float f2) {
        System.out.println(f1 + ", " + f2);
    }

    // 1.3 um float e uma String, nessa ordem
    public void exibir(float f, String s) {
        System.out.println(f + ", " + s);
    }

    // 1.4 uma String e um float, nessa ordem
    public void exibir(String s, float f) {
        System.out.println(s + ", " + f);
    }

    // 1.5 três Strings
    public void exibir(String s1, String s2, String s3) {
        System.out.println(s1 + ", " + s2 + ", " + s3);
    }

    // 1.6 dois ints e uma String, nessa ordem
    public void exibir(int i1, int i2, String s) {
        System.out.println(i1 + ", " + i2 + ", " + s);
    }

    // método principal
    public static void main(String[] args) {
        Impressora imp = new Impressora();

        imp.exibir(3.14f);                               // um float
        imp.exibir(1.1f, 2.2f);                          // dois floats
        imp.exibir(5.5f, "valor float");                 // float e string
        imp.exibir("texto", 7.7f);                       // string e float
        imp.exibir("um", "dois", "três");                // três strings
        imp.exibir(10, 20, "soma de inteiros");          // dois ints e uma string
    }
}
