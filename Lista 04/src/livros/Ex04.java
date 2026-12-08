package livros;

public class Ex04 {

    public static void main(String[] args) {
        
        Livros[] livros = new Livros[5];
        livros[0] = new Livros("O Senhor dos Anéis", "J.R.R. Tolkien", 39.90);
        livros[1] = new Livros("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 29.90);
        livros[2] = new Livros("O Código Da Vinci", "Dan Brown", 24.90);
        livros[3] = new Livros("A Culpa é das Estrelas", "John Green", 19.90);
        livros[4] = new Livros("Divergente", "Veronica Roth", 34.90);

        //livro mais caro
        double precoMaisCaro = 0.0;
        String tituloMaisCaro = "";
        for (int i = 0; i < livros.length; i++) {
            if (livros[i].getPreco() > precoMaisCaro) {
                precoMaisCaro = livros[i].getPreco();
                tituloMaisCaro = livros[i].getTitulo();
            }
        }
        System.out.println("Livro mais caro: " + tituloMaisCaro + " - Preço: R$" + precoMaisCaro);

        //livro mais barato
        double precoMaisBarato = livros[0].getPreco();
        String tituloMaisBarato = livros[0].getTitulo();

        for (int i = 0; i < livros.length; i++) {
            if (livros[i].getPreco() < precoMaisBarato) {
                precoMaisBarato = livros[i].getPreco();
                tituloMaisBarato = livros[i].getTitulo();
            }
        }

        System.out.println("Livro mais barato: " + tituloMaisBarato + " - Preço: R$" + precoMaisBarato);

        }
    }
