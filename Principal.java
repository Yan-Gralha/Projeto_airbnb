//Yan Ambrosio Gralha
//Victor Gouveia Pestana
//Enzo Jesael Brandão Cardeal Ortiz

package projetoairbnb;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public static List<Usuario> listaUsuarios = new ArrayList<>();
    public static List<Propriedade> listaPropriedades = new ArrayList<>();
    public static List<Reserva> listaReservas = new ArrayList<>();

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("-=- Projeto Final -=-");
        
        inicializarDados();
        
        exibirMenuLogin(); 
        
        scanner.close();
    }

    public static void inicializarDados() {

        Proprietario p1 = new Proprietario("Yan", "yan@gmail.com", "senha1");
        Proprietario p2 = new Proprietario("Victor Silva", "victorsilva@gmail.com", "senha1");

        Proprietario p3 = new Proprietario("Mafalda Rocha", "mafalda@gmail.com", "senhaProp"); 
        Cliente c1 = new Cliente("Enzo", "enzo@gmail.com", "senha2");
        Cliente c2 = new Cliente("Victor Costa", "victorcosta@gmail.com", "senha2");
        Cliente c3 = new Cliente("Enza", "enza@gmail.com", "senhaCliente"); 

        Apartamento apto1 = new Apartamento(true, "Apto Centro SP", "Compacto",
            "São Pedro", 2, 250.00, p1, 5, 20.00); 

        Casa casa1 = new Casa(true, "Casa de Férias", "Piscina e churrasqueira",
            "Osasco", 8, 400.00, p2, true, 50.00); 

        Sitio sitio1 = new Sitio(true, "Sítio Tranquilo", "Grande área verde",
            "Carapicuiba", 15, 600.00, p1, 8500.50);

        Apartamento apto2 = new Apartamento(true, "Apto Portugues", "Visto para o mar",
            "Setúbal", 4, 300.00, p3, 12, 35.00);

        Reserva reserva1 = new Reserva(apto1, c1, "26-09-2025", "31-09-2025"); 
        reserva1.fazerReserva(); 
        c1.realizarReserva(reserva1); 
        
        Reserva reserva2 = new Reserva(casa1, c2, "01-12-2025", "08-12-2025");
        reserva2.fazerReserva(); 
        c2.realizarReserva(reserva2);

        listaUsuarios.add(p1); 
        listaUsuarios.add(p2); 
        listaUsuarios.add(p3); 
        listaUsuarios.add(c1); 
        listaUsuarios.add(c2); 
        listaUsuarios.add(c3); 
        
        listaPropriedades.add(apto1);
        listaPropriedades.add(casa1);
        listaPropriedades.add(sitio1); 
        listaPropriedades.add(apto2); 
        
        listaReservas.add(reserva1);
        listaReservas.add(reserva2);


        p1.cadastrarPropriedade(apto1);
        p1.cadastrarPropriedade(sitio1);
        p2.cadastrarPropriedade(casa1);
        p3.cadastrarPropriedade(apto2);
}

    public static void exibirMenuLogin() {
        int opcao = -1;
        
        do {
            System.out.println();
            System.out.println();
            System.out.println();
            System.out.println();
            System.out.println();
            System.out.println();
            System.out.println();
            System.out.println("\n-=- Menu Principal -=-");
            System.out.println("1. Entrar como Proprietario(YAN)");
            System.out.println("2. Entrar como Cliente(Enzo))");
            System.out.println("0. Sair do Sistema");
            System.out.print("Escolha a opção: ");
            
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                opcao = -1;
            }
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    Proprietario proprietarioLogado = (Proprietario) listaUsuarios.get(0); 
                    menuProprietario(proprietarioLogado);
                    break;
                case 2:
                    Cliente clienteLogado = (Cliente) listaUsuarios.get(3); 
                    menuCliente(clienteLogado);
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
    
    public static void menuProprietario(Proprietario proprietarioLogado) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n-=- Menu Proprietario: " + proprietarioLogado.getNome() + " -=-");
            System.out.println("1. Listar SUAS Propriedades");
            System.out.println("2. Verificar Propriedades ALUGADAS");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha: ");
            
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                opcao = -1;
            }
            scanner.nextLine(); 
            
            switch (opcao) {
                case 1:
                    proprietarioLogado.listarPropriedades();
                    break;
                case 2:
                    proprietarioLogado.listarPropriedadesAlugadas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
    
    public static void menuCliente(Cliente clienteLogado) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n-=- Menu Cliente: " + clienteLogado.getNome() + " -=-");
            System.out.println("1. Consultar Propriedades DISPONÍVEIS");
            System.out.println("2. Listar MINHAS Reservas");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha: ");
            
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                opcao = -1;
            }
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    clienteLogado.listarPropriedadesDisponiveis(listaPropriedades);
                    break;
                case 2:
                    clienteLogado.listarReservas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public static void listarUsuarios() {
        System.out.println("\n-=- LISTAGEM DE USUÁRIOS -=-");
        for (int i = 0; i < listaUsuarios.size(); i++) {
            System.out.println("---------------------------------");
            listaUsuarios.get(i).imprimirDados(); 
        }
        System.out.println("---------------------------------");
    }

    public static void listarPropriedades() {
        System.out.println("\n-=- LISTAGEM DE PROPRIEDADES -=-");
        for (int i = 0; i < listaPropriedades.size(); i++) {
            System.out.println("---------------------------------");
            listaPropriedades.get(i).imprimirDados(); 
        }
        System.out.println("---------------------------------");
    }
    
    public static void listarReservas() {
        System.out.println("\n-=- LISTAGEM DE RESERVAS -=-");
        if (listaReservas.isEmpty()) {
            System.out.println("Nenhuma reserva registrada.");
            return;
        }
        for (int i = 0; i < listaReservas.size(); i++) {
            listaReservas.get(i).imprimirReserva();
        }
    }
}
