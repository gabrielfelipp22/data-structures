package lab_ordenacao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ordenacao implements Ordenacao_IF{

	public boolean checaVetorOrdenado(Pessoa[] pessoas) { //Método brinde pra ajudar a testar os algoritmos implementados
		for (int i = 1; i < pessoas.length; i++) {
			if (pessoas[i - 1].getIdade() > pessoas[i].getIdade()) {
				return false;
			} else if (pessoas[i - 1].getIdade() == pessoas[i].getIdade()) {
				if (pessoas[i - 1].getNome().compareTo(pessoas[i].getNome()) > 0) {
					return false;
				}
			}
		}
		return true;
	}

	@Override
	public void bubbleSort(Pessoa[] pessoas) {
		  int n = pessoas.length;
		  
	        for (int i = 0; i < n - 1; i++) {
	            boolean trocou = false;
	 
	            for (int j = 0; j < n - 1 - i; j++) {
	                if (pessoas[j].getIdade() > pessoas[j + 1].getIdade()) {
	                    Pessoa temp = pessoas[j];
	                    pessoas[j] = pessoas[j + 1];
	                    pessoas[j + 1] = temp;
	                    trocou = true;
	                }
	            }
	 
	            if (!trocou) break;
	        }
		
	}

	@Override
	public void selectionSort(Pessoa[] pessoas) {
		 int n = pessoas.length;
		 
	        for (int i = 0; i < n - 1; i++) {
	            int menor = i;                       
	 
	            for (int j = i + 1; j < n; j++) {
	                if (pessoas[j].getIdade() < pessoas[menor].getIdade()) {
	                    menor = j;
	                }
	            }
	            if (menor != i) {                   
	                Pessoa temp = pessoas[i];
	                pessoas[i] = pessoas[menor];
	                pessoas[menor] = temp;
	            }
	        }
	}

	@Override
	public void insertionSort(Pessoa[] pessoas) {
		 for (int i = 1; i < pessoas.length; i++) {
	            Pessoa chave = pessoas[i];           
	            int j = i - 1;
	 
	            while (j >= 0 && pessoas[j].getIdade() > chave.getIdade()) {
	                pessoas[j + 1] = pessoas[j];
	                j--;
	            }
	 
	            pessoas[j + 1] = chave; 
		 }
	}

	  @Override
	    public void mergeSort(Pessoa[] pessoas) {
	        if (pessoas.length < 2) {
	        		return;
	        }
	 
	        Pessoa[] aux = new Pessoa[pessoas.length];
	        ordenar(pessoas, aux, 0, pessoas.length - 1);
	    }
	 
	    private void ordenar(Pessoa[] pessoas, Pessoa[] aux, int ini, int fim) {
	        if (ini >= fim) return;
	 	        int meio = (ini + fim) / 2;
	 
	        ordenar(pessoas, aux, ini, meio);
	        ordenar(pessoas, aux, meio + 1, fim);
	        intercalar(pessoas, aux, ini, meio, fim);
	    }
	 
	    private void intercalar(Pessoa[] pessoas, Pessoa[] aux, int ini, int meio, int fim) {
	        for (int k = ini; k <= fim; k++) {
	            aux[k] = pessoas[k];
	        }
	 
	        int i = ini;
	        int j = meio + 1;
	 
	        for (int k = ini; k <= fim; k++) {
	            if (i > meio) {
	                pessoas[k] = aux[j++];
	            } else if (j > fim) {
	                pessoas[k] = aux[i++];
	            } else if (aux[i].compareTo(aux[j]) <= 0) { 
	                pessoas[k] = aux[i++];
	            } else {
	                pessoas[k] = aux[j++];
	            }
	        }
	    }
}
