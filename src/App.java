public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Introduzca la altura de la figura: "));
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < altura; j++) {
                System.out.print((i == 0 || i == j) ? "*" : (j == altura-1) ? "*" : " ");
            }
            System.out.println();
        }
    }
}
