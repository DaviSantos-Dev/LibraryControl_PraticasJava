public class Main {
    public static void main(String[] args) {
        // Testando as classes do programa
        Biblioteca library = new Biblioteca();

        // Criando Livros para Biblioteca
        Livro[] livros = new Livro[5];
        livros[0] = new Livro("Revolução Moral", "Kris Valotton");
        livros[1] = new Livro("Até que nada mais importe", "Luciano Subirá");
        livros[2] = new Livro("Como ser um cristão inútil", "Rodrigo Bibo");
        livros[3] = new Livro("O Deus que destrói sonhos", "Rodrigo Bibo");
        livros[4] = new Livro("O gatilho", "Teo Hayashi");

        // Criando Usuarios
        Usuario[] usuarios = new Usuario[2];
        usuarios[0] = new Usuario("Davi Santos", true);
        usuarios[1] = new Usuario("Jeronimo", false);

        //Adicionando Livros e Usuarios na biblioteca
        for(Livro livro: livros){
            library.novoLivro(livro);
        }
        for(Usuario usuario: usuarios){
            library.novoUsuario(usuario);
        }

        /*Listando itens
        library.listarLivros();
        library.listarUsuarios();
        */

        //Testando Emprétimos de livros
        library.emprestarLivro(1, 3);
        library.emprestarLivro(1, 5);

        usuarios[0].mostrarLivrosEmprestados();

        library.devolverLivro(1, 5);

        System.out.println("/////////////////////////////");
        usuarios[0].mostrarLivrosEmprestados();

    }
}