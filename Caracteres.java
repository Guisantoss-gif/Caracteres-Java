public class Caracteres {
    public static void main(String[] args) {

        char[] array = new char[256];

        for (int i = 0; i < 256; i++) {
            array[i] = (char) i;
        }

        for (int i = 0; i < 256; i++) {
            System.out.println(i + " -> " + array[i]);
        }

        System.out.println("Criado por Guilherme Oliveira Santos");
    }
}