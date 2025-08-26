public class teste {
public static void main(String[] args) {
Arvore arvore = new Arvore();
// Ex1
arvore.addNode(3, "Raiz");
arvore.addNode(7, "Filho1");
arvore.addNode(8, "Filho2");
arvore.addNode(9, "Filho3");
arvore.addNode(10, "Filho4");
arvore.addNode(5, "Filho5");
//ex2
arvore.addNode(2, "Filho6");
//ex3
System.out.println("preOrder: \n");
arvore.preOrder();
System.out.println("\n");
//ex4
System.out.println("postOrder: \n");
arvore.postOrder();
System.out.println("\n");
//ex5
System.out.println("inOrder: \n");
arvore.inOrder();
System.out.println("\n");
//ex6
boolean ex6 = arvore.contem(2);
System.out.println(ex6 + "\n");;
//ex7
int ex7 = arvore.menorElemento();
System.out.println(ex7 + "\n");
//ex8
int ex8 = arvore.quantidadeNos();
System.out.println(ex8 + "\n");
//ex9
double ex9 = arvore.mediaValores();
System.out.println(ex9 + "\n");
//ex10
int ex10 = arvore.altura();
System.out.println(ex10 + "\n");
//ex11
int ex11 = arvore.quantidadeNulls();
System.out.println(ex11 + "\n");
//ex12
arvore.imprimirMultiplosDeDois();
//ex13
int ex13 = arvore.somaElementos();
System.out.println(ex13 + "\n");
}

}
