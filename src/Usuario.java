import java.util.ArrayList;
import java.util.List;

public class Usuario {
    //Atributos
    private int idUsuario;
    private String nome;
    private int limiteDeEmprestimos;
    private List<Livro> livrosEmprestados = new ArrayList<>();
    private boolean usuarioPremium;

    //Construtor
    public Usuario(String nome, boolean usuarioPremium) {
        this.nome = nome;
        this.usuarioPremium = usuarioPremium;
        definirLimite();
    }

    //Getters e Setters
    public int getIdUsuario() {
        return idUsuario;
    }
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getLimiteDeEmprestimos() {
        return limiteDeEmprestimos;
    }
    public List<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }
    public boolean isUsuarioPremium() {
        return usuarioPremium;
    }
    public void setUsuarioPremium(boolean usuarioPremium) {
        this.usuarioPremium = usuarioPremium;
        definirLimite();
    }


    //Metodos
    @Override
    public String toString() {
        return "Nome: " + this.nome + "\n" +
                "ID: " + this.idUsuario + "\n" +
                "Premium ativado: " + this.usuarioPremium;
    }

    private void definirLimite() {
        if (usuarioPremium){
            this.limiteDeEmprestimos = 5;
        } else{
            limiteDeEmprestimos = 3;
        }
    }
    public boolean verificarLimite(){
        if(livrosEmprestados.size() < limiteDeEmprestimos){
            return true; // Significa tem limite disponível
        }else{
            return false; // Sem limite disponível
        }
    }
    public void pegarLivro(Livro livro){
        this.livrosEmprestados.add(livro);
    }
    public void devolverLivro(Livro livro){
        this.livrosEmprestados.remove(livro);
    }
    public void mostrarLivrosEmprestados(){
        for (Livro livro : livrosEmprestados){
            System.out.println("==================================");
            System.out.println(livro.toString());
            System.out.println("==================================");
        }
    }
}
