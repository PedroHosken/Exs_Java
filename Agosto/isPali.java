/**
 * Questão do Palindromo
 * @author Pedro Hosken
 * @version 1.0 - 30/08/2025
 */

// ----------- Dependências --------- //
import java.util.*;

public class isPali {
    /*
     * Metódo pali
     * Objetivo: testar se o número é ou não palindromo
     * 
     * @param int x
     * 
     * @var boolean is
     * 
     * @var String line
     * 
     */

    public static boolean Pali(int x) {
        // def
        boolean is = true;
        // converter para String
        String linha = String.valueOf(x);
        // System.out.println(linha);
        // analisar caractere por caractere
        for (int i = 0, z = linha.length() - 1; i >= z; i++, z--) {
            if (linha.charAt(i) != linha.charAt(z)) {
                is = false;
                i = z + 1;
            }
        }
        // return121
        return is;
    }

    /*
     * Metodo Main
     * Objetivo: ler a número do teclado e chamar o metodo is.
     * 
     * @var bololean is
     * 
     * @var int x
     * 
     * @var Scanner sc
     * 
     */
    public static void main(String[] args) {
        // def
        boolean is = false;
        Scanner sc = new Scanner(System.in);
        int x = 0;
        // ler palavra
        x = sc.nextInt();
        // System.out.println(x);
        is = Pali(x);
        System.out.println(is);
        sc.close();

    }
}