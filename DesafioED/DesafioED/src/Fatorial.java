public class Fatorial {

    public static int calcularFatorial(int i) {
        if (i == 0 || i == 1) { 
            return 1;
        }
        return i * calcularFatorial(i - 1); 
    }
    public static void main(String[] args) {
        int num = 7;
        int res = calcularFatorial(num);
        System.out.println("O fatorial: " + num + " é: " + res);
    }
}

