package br.com.jpa.clinica;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("clinicaPU");
		EntityManager em = emf.createEntityManager();

		Medico medico = new Medico();
		medico.setNome("Dr. Matheus");
		medico.setEspecialidade("Neurocirurgião");

		Paciente paciente = new Paciente();
		paciente.setNome("Marcelo Grohe🇪🇪");
		paciente.setCpf("111.222.333-44");

		em.getTransaction().begin();
		em.persist(medico);
		em.persist(paciente);
		em.getTransaction().commit();

		Consulta consulta = new Consulta();
		consulta.setMedico(medico);
		consulta.setPaciente(paciente);
		consulta.setDataHora(LocalDateTime.of(2025, 7, 17, 13, 30));

		em.getTransaction().begin();
		em.persist(consulta);
		em.getTransaction().commit();

		System.out.println("Consulta agendada com sucesso!😀");

		System.out.println("\n=== Lista de Consultas ===");
		List<Consulta> consultas = em.createQuery("SELECT c FROM Consulta c", Consulta.class).getResultList();
		DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm");
		System.out.println("------------------------------");
		for (Consulta c : consultas) {
			System.out.println("Consulta ID: " + c.getId());
			System.out
					.println("Médico👨‍⚕️: " + c.getMedico().getNome() + " (" + c.getMedico().getEspecialidade() + ")");
			System.out.println("Paciente😷: " + c.getPaciente().getNome() + " - CPF: " + c.getPaciente().getCpf());
			System.out.println("Data📅: " + c.getDataHora().format(formatterData));
			System.out.println("Hora🕐: " + c.getDataHora().format(formatterHora));
			System.out.println("------------------------------");
		}

		em.close();
		emf.close();
	}
}
