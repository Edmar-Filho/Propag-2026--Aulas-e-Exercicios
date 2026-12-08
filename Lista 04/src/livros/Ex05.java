package livros;

public class Ex05 {

    public static void main(String[] args) {
        Livros[] livros = new Livros[5];
        livros[0] = new Livros("O Senhor dos Anéis", "J.R.R. Tolkien", 59.90);
        livros[1] = new Livros("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 59.90);
        livros[2] = new Livros("O Código Da Vinci", "Dan Brown", 34.90);
        livros[3] = new Livros("A Culpa é das Estrelas", "John Green", 29.90);
        livros[4] = new Livros("Divergente", "Veronica Roth", 34.90);

        //contar quantos livros tem preço maior que 50.0
        int contador = 0;
        for (int i = 0; i < livros.length; i++) {
            if (livros[i].getPreco() > 50.0) {
                contador++;
            }
        }
        System.out.println("Quantidade de livros com preço maior que 50.0: " + contador);
    }

}
