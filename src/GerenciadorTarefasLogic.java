import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.lang.reflect.Type;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class GerenciadorTarefasLogic {
    private ArrayList<Tarefa> tarefas;
    private int proximoId;
    private final Gson gson;

    public GerenciadorTarefasLogic() {
        this.tarefas = new ArrayList<>();
        this.proximoId = 1;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    // CREATE - Criar nova tarefa
    public Tarefa criarTarefa(String titulo, String descricao, int prioridade) {
        String dataAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        Tarefa novaTarefa = new Tarefa(proximoId, titulo, descricao, "Pendente", dataAtual, prioridade);
        tarefas.add(novaTarefa);
        proximoId++;
        return novaTarefa;
    }

    // READ - Listar todas as tarefas
    public List<Tarefa> listarTarefas() {
        return new ArrayList<>(tarefas);
    }

    // READ - Buscar tarefa por ID
    public Tarefa buscarTarefaPorId(int id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                return tarefa;
            }
        }
        return null;
    }

    // READ - Buscar tarefas por status
    public List<Tarefa> buscarTarefasPorStatus(String status) {
        List<Tarefa> resultado = new ArrayList<>();
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getStatus().equalsIgnoreCase(status)) {
                resultado.add(tarefa);
            }
        }
        return resultado;
    }

    // UPDATE - Atualizar tarefa
    public boolean atualizarTarefa(int id, String titulo, String descricao, String status, int prioridade) {
        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa != null) {
            tarefa.setTitulo(titulo);
            tarefa.setDescricao(descricao);
            tarefa.setStatus(status);
            tarefa.setPrioridade(prioridade);

            if (status.equalsIgnoreCase("Concluída")) {
                String dataConclusao = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
                tarefa.setDataConclusao(dataConclusao);
            }
            return true;
        }
        return false;
    }

    // DELETE - Excluir tarefa
    public boolean excluirTarefa(int id) {
        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa != null) {
            tarefas.remove(tarefa);
            return true;
        }
        return false;
    }

    // ===== Persistência =====

    public void salvarEmArquivo(String caminhoArquivo) {
        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            writer.write(gson.toJson(tarefas));
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar tarefas em arquivo: " + e.getMessage(), e);
        }
    }

    public void carregarDeArquivo(String caminhoArquivo) {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            return; // nada para carregar
        }
        try (FileReader reader = new FileReader(arquivo)) {
            Type listType = new TypeToken<ArrayList<Tarefa>>() {}.getType();
            ArrayList<Tarefa> carregadas = gson.fromJson(reader, listType);
            tarefas.clear();
            if (carregadas != null) {
                tarefas.addAll(carregadas);
            }
            atualizarProximoId();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar tarefas do arquivo: " + e.getMessage(), e);
        }
    }

    private void atualizarProximoId() {
        int max = 0;
        for (Tarefa t : tarefas) {
            if (t.getId() > max) {
                max = t.getId();
            }
        }
        proximoId = max + 1;
    }

    // Métodos auxiliares
    public int getTotalTarefas() {
        return tarefas.size();
    }

    public int getTarefasPendentes() {
        return buscarTarefasPorStatus("Pendente").size();
    }

    public int getTarefasConcluidas() {
        return buscarTarefasPorStatus("Concluída").size();
    }
}