import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    //Atributos
    private List<Livro> listaDeLivros = new ArrayList<>();
    private List<Usuario> listaDeUsuarios = new ArrayList<>();
    private int lastIdLivro = 0;
    private int lastIdUsuario = 0;

    //Metodos
    public void novoLivro(Livro livro){
        listaDeLivros.add(livro);
        livro.setIdLivro(++lastIdLivro);
    }
    public void novoUsuario(Usuario usuario){
        listaDeUsuarios.add(usuario);
        usuario.setIdUsuario(++lastIdUsuario);
    }
    public Livro encontrarLivro(int idLivro){
        for (Livro livro : listaDeLivros){
            if (livro.getIdLivro() == idLivro){
                return livro;
            }
        }
        return null;
    }
    public Usuario encontrarUsuario(int idUsuario){
        for (Usuario usuario : listaDeUsuarios){
            if (usuario.getIdUsuario() == idUsuario){
                return usuario;
            }
        }
        return null;
    }
    public void emprestarLivro(int idUsuario, int idLivro){
        // Encontra o livro e usuário nas respectivas listas, e gera uma variável tipo referência para livro e usuário
        Livro livro = encontrarLivro(idLivro);
        Usuario usuario = encontrarUsuario(idUsuario);

        // Verifica se livro está disponível e se usuário tem limite
        if (livro.isDisponivel() && usuario.verificarLimite()){
            livro.setDisponivel(false);
            usuario.pegarLivro(livro);
        }
    }
    public void devolverLivro(int idUsuario, int idLivro){
        // Encontra o livro e usuário nas respectivas listas, e gera uma variável tipo referência para livro e usuário
        Livro livro = encontrarLivro(idLivro);
        Usuario usuario = encontrarUsuario(idUsuario);

        if (!livro.isDisponivel() && usuario.getLivrosEmprestados().contains(livro)){
            livro.setDisponivel(true);
            usuario.devolverLivro(livro);
        }
    }
    public void listarLivros(){
        for (int i = 0 ; i<listaDeLivros.size(); i++){
            System.out.println("==================================");
            System.out.printf("Livro: %d \n", i + 1);
            System.out.println("==================================");
            System.out.println(listaDeLivros.get(i).toString());
            System.out.println("==================================\n");
        }
    }
    public void listarUsuarios(){
        for (int i = 0; i< listaDeUsuarios.size(); i++){
            System.out.println("==================================");
            System.out.printf("Usuario %d \n", i + 1);
            System.out.println("==================================");
            System.out.println(listaDeUsuarios.get(i).toString());
            System.out.println("==================================\n");
        }
    }
}
