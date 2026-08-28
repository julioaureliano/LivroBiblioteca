
package livrobiblioteca;

public class LivroBiblioteca {

   
    public static void main(String[] args) {
        LIvroBiblioteca2 livro01 = new LIvroBiblioteca2();
        
        livro01.seTitulo("persy jackson");
        System.out.println(livro01.getTitulo());
        
        livro01.setAutor("Julio Cesar");
        System.out.println(livro01.getAutor());
        
        
        System.out.println("O livro esta disponivel");
        System.out.println(livro01.estaDisponivel());
        
        System.out.println("------------------");
        livro01.pegarEmprestado();
        System.out.println(livro01.estaDisponivel());
        
        System.out.println("-----------------------");
        System.out.println("Nova Atualizacao");
        livro01.Devolver();
        livro01.Devolver();
    }
    
}
