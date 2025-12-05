public class BinDec {

    public static int converterBinario(int pot, int bin) {
    
        if (bin == 0) {
            return 0;
        }

        int ultimo = bin % 10;
        int atual = ultimo * (int) Math.pow(2, pot);

        return atual + converterBinario(pot + 1, bin / 10);
    }
    public static void main(String[] args) {
        int bin = 11011; 
        
        int dec = converterBinario(0, bin);
        
        System.out.println("O binário: " + bin + " em decimal: " + dec);
    }
}

