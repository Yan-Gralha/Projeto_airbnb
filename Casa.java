package projetoairbnb;

public class Casa extends Propriedade {

    private boolean possuiPiscina;
    private double precoPorPessoa;

    public Casa(boolean disponivel, String titulo, String descricao, String localizacao, 
                int capacidade, double precoPorNoite, Proprietario proprietario, 
                boolean possuiPiscina, double precoPorPessoa) {
        
        super(disponivel, titulo, descricao, localizacao, capacidade, 
              precoPorNoite, proprietario);
        
        this.possuiPiscina = possuiPiscina;
        this.precoPorPessoa = precoPorPessoa;
    }

    public void imprimirDados() {
        System.out.println("-=- Dados da Casa -=-");
        System.out.println("Titulo: " + getNomePropriedade());
        System.out.println("Localização: " + getLocalizacao());
        System.out.println("Capacidade: " + getCapacidade() + " pessoas");
        System.out.println("Proprietário: " + getProprietario().getNome());
        System.out.println("Status: " + (verificarDisponivel() ? "Disponivel" : "Alugado"));
        System.out.println("Possui Piscina: " + (this.possuiPiscina ? "Sim" : "Não"));
        System.out.println("Preço Base por Noite: R$ " + getPrecoPorNoite());
    }

    public double calcularPrecoTotal(int dias) {
        double precoDiarioTotal = getPrecoPorNoite() + this.precoPorPessoa;
        return precoDiarioTotal * dias;
    }

    public boolean getPossuiPiscina() {
        return possuiPiscina;
    }

    public void setPossuiPiscina(boolean possuiPiscina) {
        this.possuiPiscina = possuiPiscina;
    }

    public double getPrecoPorPessoa() {
        return precoPorPessoa;
    }

    public void setPrecoPorPessoa(double precoPorPessoa) {
        this.precoPorPessoa = precoPorPessoa;
    }
}
