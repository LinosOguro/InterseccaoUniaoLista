package controller;

import br.elinos.ListaGenerica.Lista;
import br.elinos.ListaGenerica.SetLista;

public class ListaController {

	// Intersecção
	public Lista<Integer> interseccao(Lista<Integer> A, Lista<Integer> B) throws Exception {
		SetLista<Integer> I = new SetLista<>();
		
		for (int i = 0; i < A.size(); i++) {
			Integer vA = A.get(i);
			
			for (int j = 0; j < B.size(); j++) {
				Integer vB = B.get(j);
				
				if (vA == vB) {
					if (!I.contains(vA)) {
						I.addLast(vA);
					}
				}
			}
		}
		return I;
	}
	
	// União 
	public Lista<Integer> uniao(Lista<Integer> A, Lista<Integer> B) throws Exception {
		SetLista<Integer> U = new SetLista<>();
		
		for (int i = 0; i < A.size(); i++) {
			Integer valor = A.get(i);
			
			if (!U.contains(valor)) {
				U.addLast(valor);
			}
		}
		
		for (int i = 0; i < B.size(); i++) {
			Integer valor = B.get(i);
			
			if (!U.contains(valor)) {
				U.addLast(valor);
			}
		}
		return U;
	}
	
	public void imprimeLista(Lista<Integer> lista) throws Exception{
		System.out.print("[");
		
		for (int i = 0; i < lista.size(); i++) {
			System.out.print(lista.get(i));

            if (i < lista.size() - 1) {
                System.out.print(",");
            }
		}
		System.out.println("]");
	}
}
