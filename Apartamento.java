package projetoairbnb;

public class Apartamento extends Propriedade {

    private int andar;
    private double taxa;


    public Apartamento(boolean disponivel, String titulo, String descricao, String localizacao,
            int capacidade, double precoPorNoite, Proprietario proprietario,
            int andar, double taxa) { 

        super(disponivel, titulo, descricao, localizacao, capacidade,
                precoPorNoite, proprietario);

        this.andar = andar;
        this.taxa = taxa;
    }

    public void imprimirDados() {
        System.out.println("-=- Dados do Apartamento -=-");
        System.out.println("Título: " + getNomePropriedade());
        System.out.println("Localização: " + getLocalizacao());
        System.out.println("Capacidade: " + getCapacidade() + " pessoas");
        System.out.println("Proprietário: " + getProprietario().getNome());
        System.out.println("Status: " + (verificarDisponivel() ? "Disponivel" : "Alugado"));
        System.out.println("Andar: " + this.andar);
        System.out.println("Taxa Fixa: R$ " + this.taxa);
        System.out.println("Preço Base por Noite: R$ " + getPrecoPorNoite());
    }

    public double calcularPrecoTotal(int dias) {

        return this.taxa + (getPrecoPorNoite() * dias);
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }
}
