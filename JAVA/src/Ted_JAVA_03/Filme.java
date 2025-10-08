package Ted_JAVA_03;

public class Filme {
    private String nome;
    private String genero;
    private int ano;
    private int duracao; // em minutos
    private double somaNotas = 0;
    private int qtdAvaliacoes = 0;

    // Construtor
    public Filme(String nome, String genero, int ano, int duracao) {
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
        this.duracao = duracao;
    }

    // Métodos Getters e Setters (caso queira alterar dados futuramente)
    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    public int getAno() {
        return ano;
    }

    public int getDuracao() {
        return duracao;
    }

    // Método 1: Exibir detalhes do filme
    public void exibirDetalhes() {
        System.out.println("\n====== DETALHES DO FILME ======");
        System.out.println("Nome: " + nome);
        System.out.println("Gênero: " + genero);
        System.out.println("Ano de lançamento: " + ano);
        System.out.println("Duração: " + duracao + " minutos");
        System.out.println("Média de avaliações: " + calcularMediaAvaliacoes());
    }

    // Método 2: Avaliar o filme
    public void avaliar(int nota) {
        if (nota >= 0 && nota <= 10) {
            somaNotas += nota;
            qtdAvaliacoes++;
            System.out.println("Avaliação registrada com sucesso!");
        } else {
            System.out.println("Nota inválida! Informe uma nota entre 0 e 10.");
        }
    }

    // Método 3: Calcular média das avaliações
    public double calcularMediaAvaliacoes() {
        if (qtdAvaliacoes == 0) {
            return 0.0;
        }
        return somaNotas / qtdAvaliacoes;
    }
}
