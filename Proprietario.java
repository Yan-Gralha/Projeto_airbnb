package projetoairbnb;

import java.util.ArrayList;
import java.util.List;

public class Proprietario extends Usuario {

    private List<Propriedade> propriedadesCadastradas = new ArrayList<>();

    public Proprietario(String nome, String email, String senha) {
        super(nome, email, senha);
    }
    
    public void imprimirDados() {
        System.out.println("Tipo: Proprietario");
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Propriedades Cadastradas: " + propriedadesCadastradas.size());
    }

    public void cadastrarPropriedade(Propriedade novaPropriedade) {
        this.propriedadesCadastradas.add(novaPropriedade);
    }
    
    public void listarPropriedades() {
        System.out.println(" Propriedades de  " + getNome() + " ---");

        for (int i = 0; i < propriedadesCadastradas.size(); i++) {
            propriedadesCadastradas.get(i).imprimirDados();
        }
    }

    public void listarPropriedadesAlugadas() {
        System.out.println(" Propriedades Alugadas de  " + getNome() + " ---");
        boolean achou = false;
        
   
        for (int i = 0; i < propriedadesCadastradas.size(); i++) {

            Propriedade imovel = propriedadesCadastradas.get(i);
            
            if (!imovel.verificarDisponivel()) {
                imovel.imprimirDados();
                achou = true;
            }
        }
        if (!achou) {
            System.out.println("Nenhuma propriedade alugada no momento");
        }
    }
    
    public List<Propriedade> getPropriedades() {
        return this.propriedadesCadastradas;
    }
    
    public void setPropriedades(List<Propriedade> propriedades) { 
        this.propriedadesCadastradas = propriedades;
    }
}
