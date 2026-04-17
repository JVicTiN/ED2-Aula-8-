import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Arvore arvore = new Arvore();
        Random rand = new Random();

        int[] numeros = new int[20];

        System.out.println("Números inseridos:");

        for (int i = 0; i < 20; i++) {
            int num = rand.nextInt(101);
            numeros[i] = num;
            System.out.print(num + " ");
            arvore.raiz = arvore.inserir(arvore.raiz, num);
        }

        System.out.println("\n\n--- Percursos ---");

        System.out.print("Pré-ordem: ");
        arvore.preOrdem(arvore.raiz);

        System.out.print("\nIn-ordem: ");
        arvore.inOrdem(arvore.raiz);

        System.out.print("\nPós-ordem: ");
        arvore.posOrdem(arvore.raiz);

        System.out.print("\nEm nível: ");
        arvore.emNivel();

        System.out.println("\n\nRemovendo 5 elementos:");

        for (int i = 0; i < 5; i++) {
            int num = numeros[rand.nextInt(20)];
            System.out.println("Removendo: " + num);
            arvore.raiz = arvore.remover(arvore.raiz, num);
        }

        System.out.println("\n--- Após remoção ---");

        System.out.print("Pré-ordem: ");
        arvore.preOrdem(arvore.raiz);

        System.out.print("\nIn-ordem: ");
        arvore.inOrdem(arvore.raiz);

        System.out.print("\nPós-ordem: ");
        arvore.posOrdem(arvore.raiz);

        System.out.print("\nEm nível: ");
        arvore.emNivel();
    }
}