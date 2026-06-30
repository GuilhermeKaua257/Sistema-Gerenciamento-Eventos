package principal;
import model.*;
import javax.persistence.*;
import java.util.*;
import dao.*;
import enums.*;


/*
 * No desenvolvimento do projeto utilizei a IA ChatGPT, codinome "GePeTo",
 * para me ajudar na criação de métodos e na correção de erros, pois tive
 * algumas dificuldades para configurar o JPA/Eclipse e MySQL.
 */

public class Main {
	public static void main(String[]args) {
		EntityManagerFactory  emf =
			Persistence.createEntityManagerFactory("trabjpafinal");
		
		Scanner sc = new Scanner(System.in);
		EventoDAO eventoDAO = new EventoDAO();
        ParticipanteDAO participanteDAO = new ParticipanteDAO();
        InscricaoDAO inscricaoDAO = new InscricaoDAO();
        CronogramaDAO cronogramaDAO = new CronogramaDAO();

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Evento");
            System.out.println("2 - Listar Eventos");
            System.out.println("3 - Pesquisar Evento por Nome");
            System.out.println("4 - Listar Inscricoes e Participantes");
            System.out.println("5 - Listar Cronograma");
            System.out.println("6 - Excluir Cronograma");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

            case 1:

                EventoInst evento = new EventoInst();

                System.out.print("Nome do evento: ");
                evento.setNome(sc.nextLine());

                System.out.print("Descricao: ");
                evento.setDescricao(sc.nextLine());

                System.out.print("Capacidade maxima: ");
                evento.setCapacidadeMax(sc.nextInt());
                sc.nextLine();

                eventoDAO.salvar(evento);

                System.out.println("Evento cadastrado!");
                break;

            case 2:

                List<EventoInst> eventos = eventoDAO.listarTodos();

                for (EventoInst e : eventos) {

                    System.out.println("----------------");
                    System.out.println("ID: " + e.getId());
                    System.out.println("Nome: " + e.getNome());
                    System.out.println("Descricao: " + e.getDescricao());
                    System.out.println("Capacidade: " + e.getCapacidadeMax());
                }

                break;

            case 3:

                System.out.print("Digite o nome do evento: ");
                String nome = sc.nextLine();

                Evento eventoEncontrado =
                        eventoDAO.buscarEventoNome(nome);

                if (eventoEncontrado != null) {

                    EventoInst e = (EventoInst) eventoEncontrado;

                    System.out.println("Evento encontrado:");
                    System.out.println("Nome: " + e.getNome());
                    System.out.println("Descricao: " + e.getDescricao());

                } else {

                    System.out.println("Evento nao encontrado.");
                }

                break;

            case 4:

                List<Inscricao> inscricoes =
                        inscricaoDAO.listarTodas();

                for (Inscricao i : inscricoes) {

                    System.out.println("----------------");
                    System.out.println("ID: " + i.getId());
                    System.out.println("Situacao: " + i.getSituacao());

                    if (i.getParticipante() != null) {
                        System.out.println(
                            "Participante: "
                            + i.getParticipante().getNome());
                    }
                }

                break;

            case 5:
            	System.out.print("ID do cronograma: ");
                Long idCronograma = sc.nextLong();
                sc.nextLine();

                Cronograma cronograma =
                        cronogramaDAO.BuscarPorId(idCronograma);

                if (cronograma != null) {

                    System.out.println("ID: " + cronograma.getId());
                    System.out.println("Inicio: " + cronograma.getDatainicio());
                    System.out.println("Fim: " + cronograma.getDatafim());

                    System.out.println("\nAtividades:");

                    for (Atividade a : cronograma.getAtividades()) {

                        System.out.println("----------------");
                        System.out.println("Nome: " + a.getNome());
                        System.out.println("Responsavel: " + a.getResponsavel());

                        if (a instanceof Palestra) {
                            System.out.println("Tipo: Palestra");
                        }

                        if (a instanceof Oficina) {
                            System.out.println("Tipo: Oficina");
                        }
                    }

                } else {

                    System.out.println("Cronograma nao encontrado.");
                    }

                break;

            case 6:

                System.out.print("ID do cronograma: ");
                Long idExcluir = sc.nextLong();
                sc.nextLine();

                cronogramaDAO.remover(idExcluir);

                System.out.println("Cronograma removido!");
                break;

            case 0:

                System.out.println("Encerrando...");
                break;

            default:

                System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}