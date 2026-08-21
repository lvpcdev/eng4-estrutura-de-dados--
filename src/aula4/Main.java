package aula4;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int menu = 0, valor;
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe a raiz: ");
        No raiz = new No(sc.nextInt());


        do {
            try {
                System.out.println(
                        "Selecione umas das opções abaixo\n\n" +
                                "1 - Inserir um valor\n" +
                                "2 - Remover um valor\n" +
                                "3 - Encerrar!\n");
                System.out.println("Árvore atual");
                exibirArvore(raiz, " ", false);
                menu = sc.nextInt();

                switch (menu) {
                    case 1:
                        System.out.print("Informe o valor a ser inserido: ");
                        valor = sc.nextInt();
                        raiz = inserir(raiz, valor);
                        break;
                    case 2:
                        System.out.print("Informe um valor para excluir: ");
                        valor = sc.nextInt();
                        raiz = remover(raiz, valor);
                        break;
                    case 3:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Digite um valor válido!");
                        break;
                }

            } catch(Exception e){
                System.err.println("Erro:");
                e.printStackTrace();
            } finally{
                sc.nextLine();
            }

        } while (menu != 3);
        sc.close();

    }

    public static void exibirArvore(No raiz, String prefixo, boolean ehEsquerda) {
        if (raiz != null) {
            System.out.println(prefixo + (ehEsquerda ? "├── (E) " : "└── (D) ") + raiz.valor);
            exibirArvore(raiz.esquerda, prefixo + (ehEsquerda ? "│   " : "    "), true);
            exibirArvore(raiz.direita, prefixo + (ehEsquerda ? "│   " : "    "), false);
        }
    }

    private static No remover(No no, int valor) {
        if (no == null) return null;
        if (valor < no.valor) {
            no.esquerda = remover(no.esquerda, valor);
        } else if (valor > no.valor) {
            no.direita = remover(no.direita, valor);
        } else {
            if (no.esquerda == null) return no.direita;
            if (no.direita == null) return no.esquerda;
            No sucessor = menorValor(no.direita);
            no.valor = sucessor.valor;
            no.direita = remover(no.direita, sucessor.valor);
        }
        no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));
        return rebalancear(no);
    }

    private static No menorValor(No no) {
        while (no.esquerda != null)
            no = no.esquerda;
        return no;
    }

    private static No inserir(No no, int valor){
        if(no == null) return new No(valor);


        if(valor < no.valor){
            no.esquerda = inserir(no.esquerda, valor);
        } else if (valor > no.valor) {
            no.direita = inserir(no.direita, valor);
        }else {
            return no;
        }
        no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));
        return rebalancear(no);
    }

    private static No rotacionarDireita(No raiz) {
        No x = raiz.esquerda;
        No z = x.direita;

        x.direita = raiz;
        raiz.esquerda = z;

        return x; //x é a nova raiz da sub-árvore.
    }

    private static No rotacionarEsquerda(No raiz){
        No x = raiz.direita;
        No z = x.esquerda;

        x.esquerda = raiz;
        raiz.direita = z;
        return x; //x é a nova raiz da sub-árvore.
    }

    private static No rebalancear(No no){
        int fb = fatorBalanceamento(no);
        if (fb > 1) {
            if (fatorBalanceamento(no.esquerda) < 0) {
                System.out.println("Nó " + no.valor + ": fb=" + fb + " -> Caso LR");
                no.esquerda = rotacionarEsquerda(no.esquerda);
            } else {
                System.out.println("Nó " + no.valor + ": fb=" + fb + " -> Caso LL");
            }
            return rotacionarDireita(no);
        }
        if (fb < -1){
            if (fatorBalanceamento(no.direita) > 0) {
                System.out.println("Nó " + no.valor + ": fb=" + fb + " -> Caso RL");
                no.direita = rotacionarDireita(no.direita);
            } else {
                System.out.println("Nó " + no.valor + ": fb=" + fb + " -> Caso RR");
            }
            return rotacionarEsquerda(no);
        }
        return no;
    }

    private static int altura(No no) {
        if (no == null) return 0;
        return 1 + Math.max(altura(no.esquerda),
                altura(no.direita));

    }
    private static int fatorBalanceamento(No no) {
        if (no == null) return 0;
        return altura(no.esquerda) - altura(no.direita);

    }
}