public class Livro {
    //Atributos
    private String titulo;
    private String autor;
    private boolean disponivel;

    //Construtor
    public Livro(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    //Getters e Setters
    public String getTitulo(){
        return titulo;
    }
    public String getAutor(){
        return autor;
    }
    public boolean isDisponivel(){
        return disponivel;
    }
    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }

    //toString sobreposto
    @Override
    public String toString(){
        return "Titulo: " + this.titulo + "\n" +
                "Autor: " + this.autor + "\n";
    }

}
