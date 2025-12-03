package projetoairbnb;

public abstract class Propriedade {

	private boolean disponivel;
	private String nomePropriedade;
	private String descricao;
	private String localizacao;
	private int capacidade;
	private double precoPorNoite;

	private Proprietario proprietario;

	public Propriedade(boolean disponivel,
			String nomePropriedade,
			String descricao,
			String localizacao,
			int capacidade,
			double precoPorNoite,
			Proprietario proprietario) {

		this.disponivel = disponivel;
		this.nomePropriedade = nomePropriedade;
		this.descricao = descricao;
		this.localizacao = localizacao;
		this.capacidade = capacidade;
		this.precoPorNoite = precoPorNoite;
		this.proprietario = proprietario;
	}

	public abstract void imprimirDados();

	public abstract double calcularPrecoTotal(int dias);

	public boolean verificarDisponivel() {
		return this.disponivel;
	}

	public void setDisponivel(boolean status) {
		this.disponivel = status;
	}

	public String getNomePropriedade() {
		return this.nomePropriedade;
	}

	public String getLocalizacao() {
		return this.localizacao;
	}

	public int getCapacidade() {
		return this.capacidade;
	}

	public double getPrecoPorNoite() {
		return this.precoPorNoite;
	}

	public Proprietario getProprietario() {
		return this.proprietario;
	}

	public String getNomeProprietario() {
		return this.proprietario.getNome();
	}

	public void setNomePropriedade(String nomePropriedade) {
        this.nomePropriedade = nomePropriedade;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public void setPrecoPorNoite(double precoPorNoite) {
        this.precoPorNoite = precoPorNoite;
    }
}

