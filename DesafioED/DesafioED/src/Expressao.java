import java.util.Stack;

public class Expressao {

    public static boolean verificarBalanceamento(String expressao) {
        Stack<Character> pilha = new Stack<>();

        for (int i = 0; i < expressao.length(); i++) {
            char caractere = expressao.charAt(i);

            if (caractere == '(') {
                pilha.push(caractere);
            } else if (caractere == ')') {
                if (pilha.isEmpty()) {
                    return false;
                }
                pilha.pop();
            }
        }
        return pilha.isEmpty();
    }

    public static void main(String[] args) {
        String teste1 = "(90 + 12) * (78 + 2)";
        String teste2 = "(400/200)";

        System.out.println("Balanceado? " + verificarBalanceamento(teste1));
        System.out.println("Balanceado? " + verificarBalanceamento(teste2));
    }
}