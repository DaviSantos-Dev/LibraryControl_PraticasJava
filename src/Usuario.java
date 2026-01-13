import java.util.ArrayList;
import java.util.List;

public class Usuario {
    //Atributos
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
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getLimiteDeEmprestimos() {
        return limiteDeEmprestimos;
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
                "Premium ativado: " + this.usuarioPremium + "\n";
    }

    private void definirLimite() {
        if (this.usuarioPremium){
            this.limiteDeEmprestimos = 5;
        } else{
            this.limiteDeEmprestimos = 3;
        }
    }
    public boolean verificarLimite(){
        if(this.livrosEmprestados.size() < this.limiteDeEmprestimos){
            return true;
        }else{
            return false;
        }
    }
    public void pegarLivro(Livro livro){
        this.livrosEmprestados.add(livro);
    }
    public void devolverLivro(Livro livro){
        this.livrosEmprestados.remove(livro);
    }
}
