import java.util.List;
import java.util.Scanner;

public class GerenciadorTarefas {
	private static final Scanner scanner = new Scanner(System.in);
	private static final String ARQUIVO_TAREFAS = "tarefas.json";

	public static void main(String[] args) {
		GerenciadorTarefasLogic service = new GerenciadorTarefasLogic();
		
		// Carregar tarefas existentes ao iniciar
		try {
			service.carregarDeArquivo(ARQUIVO_TAREFAS);
			System.out.println("Tarefas carregadas com sucesso!");
		} catch (Exception e) {
			System.out.println("Nenhum arquivo de tarefas encontrado. Iniciando com lista vazia.");
		}
		
		executarMenu(service);
	}

	private static void executarMenu(GerenciadorTarefasLogic service) {
        while (true) {
            System.out.println("\n=== Gerenciador de Tarefas ===");
            System.out.println("1. Criar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Buscar tarefa por ID");
            System.out.println("4. Atualizar tarefa");
            System.out.println("5. Excluir tarefa");
            System.out.println("6. Salvar tarefas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInteiro("Opção inválida. Tente novamente: ");
            switch (opcao) {
                case 1:
                    criarTarefa(service);
                    break;
                case 2:
                    listarTarefas(service);
                    break;
                case 3:
                    buscarPorId(service);
                    break;
                case 4:
                    atualizarTarefa(service);
                    break;
                case 5:
                    excluirTarefa(service);
                    break;
                case 6:
                    salvarTarefas(service);
                    break;
                case 0:
                    salvarTarefas(service);
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
	}

	private static void criarTarefa(GerenciadorTarefasLogic service) {
		System.out.println("\n-- Nova Tarefa --");
		System.out.print("Título: ");
		String titulo = lerLinha();
		System.out.print("Descrição: ");
		String descricao = lerLinha();
		System.out.print("Prioridade (1 a 5): ");
		int prioridade = lerInteiroNoIntervalo(1, 5, "Informe um número entre 1 e 5: ");

		Tarefa t = service.criarTarefa(titulo, descricao, prioridade);
		System.out.println("Tarefa criada: " + t);
		
		// Salvar automaticamente após criar
		try {
			service.salvarEmArquivo(ARQUIVO_TAREFAS);
			System.out.println("Tarefas salvas automaticamente!");
		} catch (Exception e) {
			System.out.println("Erro ao salvar automaticamente: " + e.getMessage());
		}
	}

	private static void listarTarefas(GerenciadorTarefasLogic service) {
		System.out.println("\n-- Lista de Tarefas --");
		List<Tarefa> lista = service.listarTarefas();
		if (lista.isEmpty()) {
			System.out.println("Nenhuma tarefa cadastrada.");
			return;
		}
		for (Tarefa t : lista) {
			System.out.println(t);
		}
		System.out.println("Total: " + lista.size() + " | Pendentes: " + service.getTarefasPendentes() + " | Concluídas: " + service.getTarefasConcluidas());
	}

	private static void buscarPorId(GerenciadorTarefasLogic service) {
		System.out.print("\nID da tarefa: ");
		int id = lerInteiro("Valor inválido. Informe um número: ");
		Tarefa t = service.buscarTarefaPorId(id);
		if (t == null) {
			System.out.println("Tarefa não encontrada.");
			return;
		}
		System.out.println("\n-- Detalhes --");
		System.out.println("ID: " + t.getId());
		System.out.println("Título: " + t.getTitulo());
		System.out.println("Descrição: " + t.getDescricao());
		System.out.println("Status: " + t.getStatus());
		System.out.println("Prioridade: " + t.getPrioridade());
		System.out.println("Criada em: " + t.getDataCriacao());
		System.out.println("Concluída em: " + (t.getDataConclusao().isEmpty() ? "-" : t.getDataConclusao()));
	}

	private static void atualizarTarefa(GerenciadorTarefasLogic service) {
		System.out.print("\nID da tarefa a atualizar: ");
		int id = lerInteiro("Valor inválido. Informe um número: ");
		Tarefa t = service.buscarTarefaPorId(id);
		if (t == null) {
			System.out.println("Tarefa não encontrada.");
			return;
		}

		System.out.println("Deixe em branco para manter o valor atual.");
		System.out.println("Título atual: " + t.getTitulo());
		System.out.print("Novo título: ");
		String novoTitulo = lerLinhaOpcional(t.getTitulo());

		System.out.println("Descrição atual: " + t.getDescricao());
		System.out.print("Nova descrição: ");
		String novaDescricao = lerLinhaOpcional(t.getDescricao());

		System.out.println("Status atual: " + t.getStatus());
		System.out.print("Novo status (Pendente/Em andamento/Concluída): ");
		String novoStatus = lerLinhaOpcional(t.getStatus());

		System.out.println("Prioridade atual: " + t.getPrioridade());
		System.out.print("Nova prioridade (1 a 5): ");
		Integer novaPrioridade = lerInteiroOpcionalNoIntervalo(1, 5, t.getPrioridade());

		boolean ok = service.atualizarTarefa(
				id,
				novoTitulo,
				novaDescricao,
				novoStatus,
				novaPrioridade
		);
		System.out.println(ok ? "Tarefa atualizada." : "Falha ao atualizar.");
		
		// Salvar automaticamente após atualizar
		if (ok) {
			try {
				service.salvarEmArquivo(ARQUIVO_TAREFAS);
				System.out.println("Tarefas salvas automaticamente!");
			} catch (Exception e) {
				System.out.println("Erro ao salvar automaticamente: " + e.getMessage());
			}
		}
	}

	private static void excluirTarefa(GerenciadorTarefasLogic service) {
		System.out.print("\nID da tarefa a excluir: ");
		int id = lerInteiro("Valor inválido. Informe um número: ");
		boolean ok = service.excluirTarefa(id);
		System.out.println(ok ? "Tarefa excluída." : "Tarefa não encontrada.");
		
		// Salvar automaticamente após excluir
		if (ok) {
			try {
				service.salvarEmArquivo(ARQUIVO_TAREFAS);
				System.out.println("Tarefas salvas automaticamente!");
			} catch (Exception e) {
				System.out.println("Erro ao salvar automaticamente: " + e.getMessage());
			}
		}
	}
	
	private static void salvarTarefas(GerenciadorTarefasLogic service) {
		try {
			service.salvarEmArquivo(ARQUIVO_TAREFAS);
			System.out.println("Tarefas salvas com sucesso em " + ARQUIVO_TAREFAS + "!");
		} catch (Exception e) {
			System.out.println("Erro ao salvar tarefas: " + e.getMessage());
		}
	}

	// ===== Util =====

	private static String lerLinha() {
		String s = scanner.nextLine();
		while (s.trim().isEmpty()) {
			System.out.print("Entrada vazia. Digite novamente: ");
			s = scanner.nextLine();
		}
		return s.trim();
	}

	private static String lerLinhaOpcional(String atual) {
		String s = scanner.nextLine();
		if (s.trim().isEmpty()) return atual;
		return s.trim();
	}

	private static int lerInteiro(String mensagemErro) {
		while (true) {
			String entrada = scanner.nextLine();
			try {
				return Integer.parseInt(entrada.trim());
			} catch (NumberFormatException e) {
				System.out.print(mensagemErro);
			}
		}
	}

	private static int lerInteiroNoIntervalo(int min, int max, String mensagemErro) {
		while (true) {
			int valor = lerInteiro(mensagemErro);
			if (valor >= min && valor <= max) return valor;
			System.out.print(mensagemErro);
		}
	}

	private static Integer lerInteiroOpcionalNoIntervalo(int min, int max, int atual) {
		String entrada = scanner.nextLine().trim();
		if (entrada.isEmpty()) return atual;
		try {
			int valor = Integer.parseInt(entrada);
			if (valor < min || valor > max) {
				System.out.print("Fora do intervalo. Mantendo valor atual (" + atual + ").\n");
				return atual;
			}
			return valor;
		} catch (NumberFormatException e) {
			System.out.print("Inválido. Mantendo valor atual (" + atual + ").\n");
			return atual;
		}
	}
}