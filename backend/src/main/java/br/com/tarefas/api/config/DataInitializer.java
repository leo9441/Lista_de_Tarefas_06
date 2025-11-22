package br.com.tarefas.api.config;

import br.com.tarefas.api.model.Tarefa;
import br.com.tarefas.api.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Override
    public void run(String... args) throws Exception {
        // Limpa o banco
        tarefaRepository.deleteAll();

        // Cria tarefas de exemplo
        Tarefa t1 = new Tarefa();
        t1.setTitulo("Configurar o Spring Boot");
        t1.setConcluida(true);

        Tarefa t2 = new Tarefa();
        t2.setTitulo("Corrigir o erro de CORS");
        t2.setConcluida(true);

        Tarefa t3 = new Tarefa();
        t3.setTitulo("Subir projeto no GitHub");
        t3.setConcluida(false);

        tarefaRepository.saveAll(Arrays.asList(t1, t2, t3));
        System.out.println("✅ Dados de teste inseridos com sucesso!");
    }
}