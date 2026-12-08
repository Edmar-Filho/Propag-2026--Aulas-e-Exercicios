package livros;

public class Ex11 {
    public static void main(String[] args) {
        Livros[] livros = new Livros[5];
        livros[0] = new Livros("O Senhor dos Anéis", "J.R.R. Tolkien", 39.90);
        livros[1] = new Livros("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 29.90);
        livros[2] = new Livros("O Código Da Vinci", "Dan Brown", 24.90);
        livros[3] = new Livros("A Culpa é das Estrelas", "John Green", 19.90);
        livros[4] = new Livros("Divergente", "Veronica Roth", 34.90);

        //livros por ordem de preço crescente utilizando o bubble sort
        for (int i = 0; i < livros.length - 1; i++) {
            for (int j = 0; j < livros.length - 1 - i; j++) {
                if (livros[j].getPreco() > livros[j + 1].getPreco()) {
                    Livros temp = livros[j];
                    livros[j] = livros[j + 1];
                    livros[j + 1] = temp;
                }
            }
        }
        //exibir os livros ordenados por preço
        System.out.println("Livros ordenados por preço crescente:");
        for (int i = 0; i < livros.length; i++) {
            System.out.println(livros[i].getTitulo() + " - R$" + livros[i].getPreco());
        }
        
    }

}
