package view;

import controller.ListaController;
import br.elinos.ListaGenerica.Lista;

public class Principal {

	public static void main(String[] args) {
		ListaController control = new ListaController();
		Lista<Integer> A = new Lista<>();
		Lista<Integer> B = new Lista<>();
		
		Lista<Integer> I = new Lista<>();
		Lista<Integer> U = new Lista<>();
		
		int[] listaA = {3,5,8,12,9,7,16};
		int[] listaB = {9,6,2,3,7};
		
		for (int v : listaA) {
			try {
				A.addLast(v);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		for (int v : listaB) {
			try {
				B.addLast(v);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		try {
			System.out.print("Lista A : ");
			control.imprimeLista(A);
			
			System.out.print("\nLista B: ");
			control.imprimeLista(B);
			
			System.out.print("\nIntersecção: ");
			I = control.interseccao(A, B);
			control.imprimeLista(I);
			
			System.out.print("\nUnião: ");
			U = control.uniao(A, B);
			control.imprimeLista(U);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
