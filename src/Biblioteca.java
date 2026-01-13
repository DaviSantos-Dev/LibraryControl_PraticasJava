import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    //Atributos
    private List<Livro> listaDeLivros = new ArrayList<>();
    private List<Usuario> listaDeUsuarios = new ArrayList<>();

    //Metodos
    public void novoLivro(Livro livro){
        listaDeLivros.add(livro);
    }
    public void novoUsuario(Usuario usuario){
        listaDeUsuarios.add(usuario);
    }
    public void emprestarLivro(Usuario usuario, Livro livro){
        if (livro.isDisponivel() && usuario.verificarLimite()){ //Só empresta livro se estiver disponível e se Usuario ainda tiver limite disponivel
            livro.setDisponivel(false);
            usuario.pegarLivro(livro);
        }
    }
    public void devolverLivro(Usuario usuario, Livro livro){
        if (!livro.isDisponivel()){
            livro.setDisponivel(true);
            usuario.devolverLivro(livro);
        }
    }
    public void listarLivros(){
        for (Livro livro : listaDeLivros){
            System.out.println("===================");
            System.out.println(livro.toString());
            System.out.println("===================");
        }
    }
    public void listarUsuarios(){
        for (Usuario usuario : listaDeUsuarios){
            System.out.println("===================");
            System.out.println(usuario.toString());
            System.out.println("===================");
        }
    }
}
