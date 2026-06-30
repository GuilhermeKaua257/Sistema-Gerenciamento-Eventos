package principal;
import model.*;
import javax.persistence.*;
import java.util.*;
import dao.*;
import enums.*;

public class Teste {
	
    public static void main(String[] args) {

        ParticipanteDAO participanteDAO = new ParticipanteDAO();
        EventoDAO eventoDAO = new EventoDAO();
        InscricaoDAO inscricaoDAO = new InscricaoDAO();
        CronogramaDAO cronogramaDAO = new CronogramaDAO();

        System.out.println("Test 1Participante");

        Participante participante = new Participante();
        participante.setNome("Guilherme");

        participanteDAO.salvar(participante);

        System.out.println("Participante salvo com sucesso!");



        System.out.println("\n teste 2 EVENTO");

        EventoInst evento = new EventoInst();
        evento.setNome("Semana Academica");
        evento.setDescricao("Evento de Tecnologia");

        eventoDAO.salvar(evento);

        System.out.println("Evento salvo com sucesso!");



        System.out.println("\n teste 3 buacar evento");

        Evento eventoBusca =
                eventoDAO.buscarEventoNome("Semana Academica");

        System.out.println("Evento encontrado: "
                + ((EventoInst) eventoBusca).getNome());



        System.out.println("\nteste 4 -cronograma");

        Cronograma cronograma = new Cronograma();

        cronograma.setDatainicio(new Date());
        cronograma.setDatafim(new Date());

        cronogramaDAO.salvar(cronograma);

        System.out.println("Cronograma salvo com sucesso!");



        System.out.println("\nteste 5 -incricao");

        Participante p =
                participanteDAO.buscarPoId(participante.getId());

        Evento e =
                eventoDAO.buscarEventoNome("Semana Academica");

        Inscricao inscricao = new Inscricao();

        inscricao.setParticipante(p);
        inscricao.setEvento(e);
        inscricao.setData(new Date());
        inscricao.setSituacao(StatusInscricao.Pendente);

        inscricaoDAO.salvar(inscricao);

        System.out.println("Inscricao salva com sucesso!");



        System.out.println("\nteste 6 -listar inscricao");

        for (Inscricao i : inscricaoDAO.listarTodas()) {

            System.out.println("ID: " + i.getId());

            if (i.getParticipante() != null) {
                System.out.println("Participante: "
                        + i.getParticipante().getNome());
            }

            System.out.println("Status: "
                    + i.getSituacao());

            System.out.println("------");
        }



        System.out.println("\ntesta 7 -testar os status da eventos");

        evento.setSituacao(enums.StatusEvento.Planejado);

        System.out.println("Status Evento: "
                + evento.getSituacao());



        System.out.println("\n tste 8 -testar os status do inscricao");

        System.out.println("Status Inscricao: "
                + inscricao.getSituacao());
        
        Palestra palestra = new Palestra();
        palestra.setNome("Teste Palestra");

        Oficina oficina = new Oficina();
        oficina.setNome("Teste Oficina");

        System.out.println("Herança funcionando!");



        System.out.println("\n E acabou");
    }
}
	