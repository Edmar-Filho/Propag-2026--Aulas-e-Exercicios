package livros;

public class Ex03 {


    //crie um vetor com 5 livros, cada livro deve ter título, autor e preço. Exiba os livros com preço maior que 50.0
    public static void main(String[] args) { 
        
        livros.Livros[] livros = new livros.Livros[5];
        livros[0] = new Livros("O Senhor dos Anéis", "J.R.R. Tolkien", 39.90);
        livros[1] = new Livros("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 29.90);
        livros[2] = new Livros("O Código Da Vinci", "Dan Brown", 24.90);
        livros[3] = new Livros("A Culpa é das Estrelas", "John Green", 19.90);
        livros[4] = new Livros("Divergente", "Veronica Roth", 34.90);

        //calculo do preço total e do preço médio dos livros
        double precoTotal = 0.0;
        for (int i = 0; i < livros.length; i++) {
            precoTotal += livros[i].getPreco();
        }
        double precoMedio = precoTotal / livros.length;


        System.out.println("Preço total: " + precoTotal);
        System.out.println("Preço médio: " + precoMedio);
    }
}
