package aula3;

public class Main {

    public static No rotacionarDireita(No y) {
        No x = y.esquerda;
        No t2 = x.direita;

        x.direita = y;
        y.esquerda = t2;

        return x;
    }

    public static No rotacionarEsquerda(No y) {
        No x = y.direita;
        No t2 = x.esquerda;

        x.esquerda = y;
        y.direita = t2;

        return x;
    }

    public static void emOrdem(No raiz) {
        if (raiz != null) {
            emOrdem(raiz.esquerda);
            System.out.print(raiz.valor + " ");
            emOrdem(raiz.direita);
        }
    }

    public static void exibirArvore(No raiz, String prefixo, boolean ehEsquerda) {
        if (raiz != null) {
            System.out.println(prefixo + (ehEsquerda ? "├── (E) " : "└── (D) ") + raiz.valor);
            exibirArvore(raiz.esquerda, prefixo + (ehEsquerda ? "│   " : "    "), true);
            exibirArvore(raiz.direita, prefixo + (ehEsquerda ? "│   " : "    "), false);
        }
    }

    public static void main(String[] args) {

        No y = new No(30);
        No x = new No(25);
        No t2 = new No(80);
        No z = new No(20);

        y.esquerda = x;
        y.direita = t2;

        x.esquerda = z;
        x.direita = new No(26);

        t2.esquerda = new No(50);
        t2.direita = new No(90);

        z.esquerda = new No(10);
        z.direita = new No(23);

        System.out.println("==============================================");
        System.out.println(" 1. ÁRVORE ORIGINAL (Antes da Rotação)");
        System.out.println("==============================================");
        exibirArvore(y, "", false);
        System.out.print("\nCaminhamento Em-Ordem: ");
        emOrdem(y);
        System.out.println("\n");

        No novaRaizDireita = rotacionarDireita(y);


        System.out.println("==============================================");
        System.out.println(" 2. ÁRVORE APÓS ROTAÇÃO À DIREITA");
        System.out.println("==============================================");
        exibirArvore(novaRaizDireita, "", false);
        System.out.print("\nCaminhamento Em-Ordem: ");
        emOrdem(novaRaizDireita);
        System.out.println("\n==============================================");

        No novaRaizEsqueda = rotacionarEsquerda(novaRaizDireita);

        System.out.println("==============================================");
        System.out.println(" 3. ÁRVORE APÓS ROTAÇÃO À ESQUERDA");
        System.out.println("==============================================");
        exibirArvore(novaRaizEsqueda, "", false);
        System.out.print("\nCaminhamento Em-Ordem: ");
        emOrdem(novaRaizEsqueda);
        System.out.println("\n==============================================");
    }
}
