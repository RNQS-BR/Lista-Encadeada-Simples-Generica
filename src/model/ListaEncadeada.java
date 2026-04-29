package model;

public class ListaEncadeada<T> {
     class No{
        T dado;
        No proximo;
    }
    
    No primeiro;
    public boolean isEmpty(){
      if(primeiro==null){
          return true;
      }
      return false;
    }
    
    public int size(){
        int cont = 0;
        if(!isEmpty()){
          No auxiliar = primeiro;
          while(auxiliar != null){
              cont += 1;
              auxiliar = auxiliar.proximo;
          }
        }
        return cont;
    }
    
    private No getNo(int posicao)throws Exception{
        if(isEmpty()){
            throw new Exception("fila vazia");
        }
        
        int tamanho = size();
        No auxiliar = primeiro;
        if(posicao < 0 || posicao>tamanho - 1){
            throw new Exception("Posição inválida");
        }
        int cont = 0;
        while(cont<posicao){
            auxiliar = auxiliar.proximo;
            cont += 1;
        }
        return auxiliar;
    }
    
    public void addFirst(T valor){
        No elemento = new No();
        elemento.dado = valor;
        elemento.proximo = primeiro;
        primeiro = elemento;
    }
    
    public void addLast(T valor)throws Exception{
        if (isEmpty()) {
            addFirst(valor);
        } else {
        
        int tamanho = size();
        No elemento = new No();
        elemento.dado = valor;
        elemento.proximo = null;
        No ultimo = getNo(tamanho - 1);
        ultimo.proximo = elemento;
    }
    
    }
    
    public void add(T valor, int posicao)throws Exception{
        int tamanho = size();
        if(posicao < 0 || posicao>tamanho){
            throw new Exception("Posição inválida");
        }
        
        if(posicao == 0){
            addFirst(valor);
        }else if(posicao == tamanho){
            addLast(valor);
        }else{
            No elemento = new No();
            
            elemento.dado = valor;
            No anterior = getNo(posicao - 1);
            elemento.proximo = anterior.proximo;
            anterior.proximo = elemento;
        }
    }
    
    public void removeFirst() throws Exception{
        if(isEmpty()){
            throw new Exception("Fila vazia");
        }
        primeiro = primeiro.proximo;
        
    }
    
    public void removeLast()throws Exception{
        if(isEmpty()){
            throw new Exception("Fila vazia");
        }
        
        int tamanho = size();
        if(tamanho == 1){
            removeFirst();
        }else{
            No penultimo = getNo(tamanho - 2);
            penultimo.proximo = null;
        }        
    }
    
    public void remove(int posicao) throws Exception{
      int tamanho = size(); 
      if(isEmpty()){
         throw new Exception("Fila vazia");
        }
      
      if(posicao < 0 || posicao>tamanho - 1){
         throw new Exception("Posição inválida");
        }
      
      if(posicao == 0){
          removeFirst();
      }else if(posicao == tamanho - 1){
          removeLast();
      }else{
          No anterior = getNo(posicao - 1);
          No atual = getNo(posicao);
          anterior.proximo = atual.proximo;
      }     
    }
    
    public T get(int posicao) throws Exception{
       int tamanho = size();
       if(isEmpty()){
         throw new Exception("Fila vazia");
        }
      
      if(posicao < 0 || posicao>tamanho - 1){
         throw new Exception("Posição inválida");
        }
      int cont = 0;
      No auxiliar = primeiro;
      
      while(cont < posicao){
          auxiliar = auxiliar.proximo;
          cont ++;
      }
      return auxiliar.dado;
    }   
}
