import java.lang.annotation.*;
import java.util.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Info {
    String autor();
    String versao();
}

enum Prioridade {
    BAIXA("Pouco importante"),
    MEDIA("Normal"),
    ALTA("Muito importante");

    private String descricao;

    Prioridade(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
interface Executavel {
    void executar();
}

@Info(autor = "Eric Yuji", versao = "1.2")
public class SistemaTarefas {
    public static class Tarefa<T> implements Executavel {
        private String nome;
        private Prioridade prioridade;
        private T dados;

        public Tarefa(String nome, Prioridade prioridade, T dados) {
            this.nome = nome;
            this.prioridade = prioridade;
            this.dados = dados;
        }

        public void executar() {
            System.out.println("Executando: " + nome +
                               " | Prioridade: " + prioridade +
                               " (" + prioridade.getDescricao() + ")" +
                               " | Dados: " + dados);
        }

        @Override
        public String toString() {
            return "Tarefa: " + nome +
                   " | Prioridade: " + prioridade +
                   " (" + prioridade.getDescricao() + ")" +
                   " | Dados: " + dados;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        List<Tarefa<String>> tarefas = new ArrayList<>();

        System.out.println("=== Sistema de Tarefas ===");

        boolean rodando = true;
        while (rodando) {
            System.out.println("\n--- Menu ---");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Executar tarefas");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome da tarefa: ");
                    String nome = scanner.nextLine();

                    System.out.println("Escolha a prioridade (1 = BAIXA, 2 = MEDIA, 3 = ALTA): ");
                    int opc = scanner.nextInt();
                    scanner.nextLine();

                    Prioridade prioridade;
                    switch (opc) {
                        case 1: prioridade = Prioridade.BAIXA; break;
                        case 2: prioridade = Prioridade.MEDIA; break;
                        case 3: prioridade = Prioridade.ALTA; break;
                        default: prioridade = Prioridade.MEDIA; break;
                    }

                    System.out.print("Digite os dados adicionais: ");
                    String dados = scanner.nextLine();

                    tarefas.add(new Tarefa<>(nome, prioridade, dados));
                    System.out.println("✔ Tarefa adicionada!");
                    break;

                case 2:
                    if (tarefas.isEmpty()) {
                        System.out.println("⚠ Nenhuma tarefa cadastrada!");
                    } else {
                        System.out.println("\n--- Tarefas cadastradas ---");
                        for (int i = 0; i < tarefas.size(); i++) {
                            System.out.println((i+1) + " - " + tarefas.get(i));
                        }
                    }
                    break;

                case 3:
                    if (tarefas.isEmpty()) {
                        System.out.println("⚠ Nenhuma tarefa para executar!");
                    } else {
                        System.out.println("\n=== Executando tarefas em paralelo ===");
                        for (Tarefa<String> t : tarefas) {
                            Thread th = new Thread(() -> t.executar());
                            th.start();
                        }
                    }
                    break;

                case 4:
                    rodando = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        Class<?> clazz = SistemaTarefas.class;
        if (clazz.isAnnotationPresent(Info.class)) {
            Info meta = clazz.getAnnotation(Info.class);
            System.out.println("\n[INFO SISTEMA]");
            System.out.println("Autor: " + meta.autor());
            System.out.println("Versão: " + meta.versao());
        }

        scanner.close();
        System.out.println("\nPrograma encerrado!");
    }
}
