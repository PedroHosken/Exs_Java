/**
 * Questão do Palindromo com Lista encadeada
 * @author Pedro Hosken
 * @version 1.0 - 31/08/2025
 */

// ----------- Dependências --------- //
import java.util.*;

// ---- Classe de Nó ---- //

class Node {
    public int val;
    public Node next;

    public Node() {
        this.val = 0;
        this.next = null;
    }

    public Node(int val) {
        this.val = val;
    }

    public Node(int val, Node next) {
        this.val = val;
        this.next = next;
    }
}

public class Solution {
    public static void main(String[] args) {
        // --- Exemplo 1: Lista que É um palíndromo ---
        Node head1 = new Node(1);
        head1.next = new Node(2);
        head1.next.next = new Node(2);
        head1.next.next.next = new Node(1);

        // --- Exemplo 2: Lista que NÃO é um palíndromo ---
        Node head2 = new Node(1);
        head2.next = new Node(2);
        head2.next.next = new Node(3);

        // Cria um objeto da própria classe para chamar o método
        Solution sol = new Solution();

        // Testa o primeiro caso
        boolean resultado1 = sol.isPalindrome(head1);
        System.out.println("A lista [1,2,2,1] é um palíndromo? " + resultado1); // Deve ser true

        // Testa o segundo caso
        boolean resultado2 = sol.isPalindrome(head2);
        System.out.println("A lista [1,2,3] é um palíndromo? " + resultado2); // Deve ser false
    }

    /**
     * Metodo de addNode
     * obj: formar a lista com os valores
     * 
     * @param x
     */
    static void addNode(Node head, int x) {
        // caso lista vazia
        if (head.next == null) {
            Node d = new Node(x, null);
            head.next = d;

        } // caso lista não vazia
        else {
            // Percorre a lista até encontrar o último nó
            Node atual = head;
            while (atual.next != null) {
                atual = atual.next;
            }

            Node n = new Node(x, null);
            atual.next = n;

        }
    }

    /**
     * metódo de teste de Palindromo
     * objetivo: percorrer a lista e comparar se é ou não palindromo.
     * 
     * @param head
     * @return
     */
    public boolean isPalindrome(Node head) {
        // def
        boolean is = true;
        // percorrer lista até o meio. slow and fast
        Node slow = head;
        Node fast = head;
        // O loop continua enquanto 'fast' e o nó seguinte a ele não forem nulos
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // chamar lista invertida com proximo nó do meio como cabeça
        Node reverse = reverseNode(slow.next);
        // comparar listas
        for( Node i = head, Node j = reverse; i != null && j != null; i = i.next, j = j.next){
            
        }
        // ret
        return is;

    }

    /**
     * metódo de inverter Lista
     * objetivo: inverter a lista
     * 
     * @param head
     * @return
     */
    public Node reverseNode(Node head) {
        // def
        Node future = head;
        Node prox = head;
        Node atual = head;
        // percorrer a lista e ir alterando os vetores
        while (prox != null) {
            prox = prox.next;
            future = prox.next;
            prox.next = atual;
            atual.next = null;
            atual = prox;
            prox = future;
        }
        // return
        return head;

    }
}