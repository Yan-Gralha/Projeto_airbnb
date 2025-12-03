package projetoairbnb;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {

    private List<Reserva> reservasRealizadas = new ArrayList<>();

    public Cliente(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    public void imprimirDados() {
        System.out.println("Tipo: Cliente");
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Reservas Ativas: " + reservasRealizadas.size());
    }

    public void realizarReserva(Reserva r) {
        this.reservasRealizadas.add(r);
    }
    
    public void listarReservas() {
        System.out.println("-=- Reservas de  " + getNome() + " -=-");
        
        for (int i = 0; i < reservasRealizadas.size(); i++) {
            Reserva r = reservasRealizadas.get(i);
            
            System.out.print("Reserva [" + i + "]: ");
            r.imprimirReserva();
        }
    }
    
    public void listarPropriedadesDisponiveis(List<Propriedade> todasPropriedades) {
        System.out.println("-=- Propriedades Disponiveis -=-");
        
        for (int i = 0; i < todasPropriedades.size(); i++) {
            Propriedade p = todasPropriedades.get(i); 
            
            if (p.verificarDisponivel()) {
                p.imprimirDados();
            }
        }
    }
    
    public List<Reserva> getReservasRealizadas() {
        return this.reservasRealizadas;
    }
    
    public void setReservasRealizadas(List<Reserva> reservasRealizadas) {
        this.reservasRealizadas = reservasRealizadas;
    }
}
