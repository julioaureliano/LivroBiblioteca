/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package livrobiblioteca;

/**
 *
 * @author Admin
 */
public class LIvroBiblioteca2 {
    
    private String titulo;
    private String autor;
    private boolean disponivel = true;
    
    public String getTitulo (){
        return titulo;
    }
    
    public void seTitulo(String titulo){
    if(titulo!= null && !titulo.isEmpty()){
        this.titulo = titulo;
    }else{
        System.out.println("Titulo invalido");
    }
    
   }
    
    public String getAutor(){
        return autor;   
    }
    
    public void setAutor (String autor){
        
    if(autor != null && !autor.isEmpty()){
        this.autor = autor;
        
    }else{
        System.out.println("Autor invalido");
    }
    
      
    }
    
    
    
    
    
    public boolean estaDisponivel(){
     return disponivel;
    }
            
            
    public void pegarEmprestado(){
        
        if(disponivel){
            disponivel = false;
            System.out.println("voce pegou o livro: " + titulo);
        }else{
            System.out.println("O livro" + titulo +  "nao esta disponivel ");
        }
    }
    public void Devolver(){
        
        if(!disponivel){
            disponivel = true;
            System.out.println("Voce devolveu o livro: " + titulo);
        }else{
            System.out.println("O livro " + titulo + "ja nao esta disponivel");
    }
  }
}
