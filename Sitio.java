package projetoairbnb;

public class Sitio extends Propriedade {

    private double areaTotal;

    public Sitio(boolean disponivel, String titulo, String descricao, String localizacao,
                 int capacidade, double precoPorNoite, Proprietario proprietario,
                 double areaTotal) {

        super(disponivel, titulo, descricao, localizacao, capacidade,
              precoPorNoite, proprietario);

        this.areaTotal = areaTotal;
    }

    public void imprimirDados() {
        System.out.println("-=- Dados do Sítio -=-");
        System.out.println("Título: " + getNomePropriedade());
        System.out.println("Localização: " + getLocalizacao());
        System.out.println("Capacidade: " + getCapacidade() + " pessoas");
        System.out.println("Proprietário: " + getProprietario().getNome());
        System.out.println("Status: " + (verificarDisponivel() ? "DISPONÍVEL" : "ALUGADO"));
        System.out.println("Área Total ): " + this.areaTotal);
        System.out.println("Preço Base por Noite: R$ " + getPrecoPorNoite());
    }

    public double calcularPrecoTotal(int numeroDiarias) {
        return getPrecoPorNoite() * numeroDiarias;
    }

    public double getAreaTotal() {
        return areaTotal;
    }

    public void setAreaTotal(double areaTotal) {
        this.areaTotal = areaTotal;
    }
}
