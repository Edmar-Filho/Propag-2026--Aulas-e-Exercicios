package livros;

public class Ex08 {

    public static void main(String[] args) {
        Livros[] livros = new Livros[6];
        livros[0] = new Livros("O Senhor dos Anéis", "J.R.R. Tolkien", 39.90);
        livros[1] = new Livros("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 29.90);
        livros[2] = new Livros("O Código Da Vinci", "Dan Brown", 24.90);
        livros[3] = new Livros("A Culpa é das Estrelas", "John Green", 19.90);
        livros[4] = new Livros("Divergente", "Veronica Roth", 34.90);
        livros[5] = new Livros("O Lobo Estrelado", "J.R.R. Tolkien", 32.90);

    }

    // Conta quantos livros do autor informado existem no vetor.
    static int contarLivrosPorAutor(Livros[] livros, String autor) {
        int contador = 0;
        for (int i = 0; i < livros.length; i++) {
            if (livros[i].getAutor().equals(autor)) {
                contador++;
            }
        }
        return contador;
    }

}
