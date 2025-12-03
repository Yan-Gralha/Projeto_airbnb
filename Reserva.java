package projetoairbnb;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reserva {

    private Propriedade propriedadeReservada;
    private Cliente clienteHospede; 
    private String dataCheckIn; 
    private String dataCheckOut;   
    private double custoTotal;

    public Reserva(Propriedade propriedadeReservada, Cliente clienteHospede, 
                   String dataCheckIn, String dataCheckOut) { 
        this.propriedadeReservada = propriedadeReservada;
        this.clienteHospede = clienteHospede;
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.custoTotal = 0.0; 
    }


    public void fazerReserva() {
        
        this.custoTotal = calcularCustoTotal();

        this.propriedadeReservada.setDisponivel(false);
        
        System.out.println("-=- Reserva realizada com sucesso -=-");
        System.out.println("Imóvel: " + this.propriedadeReservada.getNomePropriedade());
        System.out.println("Locatário: " + this.clienteHospede.getNome());
        System.out.println("Proprietário: " + this.propriedadeReservada.getNomeProprietario());
        System.out.println("Data de entrada: " + this.dataCheckIn);
        System.out.println("Data de Saida: " + this.dataCheckOut);
        System.out.println("Custo Total: R$ " + String.format("%.2f", this.custoTotal)); 
    }


    public double calcularCustoTotal() {
        
        int numeroNoites = (int) calcularDiferencaEmDias(); 
        

        return this.propriedadeReservada.calcularPrecoTotal(numeroNoites);
    }
    

    private long calcularDiferencaEmDias() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
            LocalDate dataInicio = LocalDate.parse(this.dataCheckIn, formatter);
            LocalDate dataFim = LocalDate.parse(this.dataCheckOut, formatter);
            

            long numeroNoites = ChronoUnit.DAYS.between(dataInicio, dataFim); 
            
            return numeroNoites > 0 ? numeroNoites : 1;
    }

    public void imprimirReserva() {
        System.out.println("-=-= Detalhas da Reserva -=-=");
        System.out.println("  Imóvel:      " + this.propriedadeReservada.getNomePropriedade());
        System.out.println("  Proprietário: " + this.propriedadeReservada.getNomeProprietario());
        System.out.println("  Locatário:   " + this.clienteHospede.getNome());
        System.out.println("  Check-in:    " + this.dataCheckIn);
        System.out.println("  Check-out:   " + this.dataCheckOut);
        System.out.println("  Custo Total: R$ " + String.format("%.2f", this.custoTotal));
    }

    public Cliente getUsuarioQueFezAReserva() {
        return this.clienteHospede;
    }

    public Propriedade getPropriedadeReservada() {
        return this.propriedadeReservada;
    }
    
    public String getDataCheckIn() {
        return this.dataCheckIn;
    }

    public String getDataCheckOut() {
        return this.dataCheckOut;
    }
}
