import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class AgendaEx4 {

    public static class Contatinho {
        private String nome;
        private String email;
        private String telefone;
        private String categoria;

        public Contatinho(String nome, String email, String telefone, String categoria) {
            this.nome = nome;
            this.email = email;
            this.telefone = telefone;
            this.categoria = categoria;
        }

        public String getNome() {
            return nome;
        }

        public String toFileString() {
            return nome + "#" + email + "#" + telefone + "#" + categoria;
        }

        @Override
        public String toString() {
            return "Nome: " + nome +
                   ", Email: " + email +
                   ", Telefone: " + telefone +
                   ", Categoria: " + categoria;
        }
    }

    public static class Agenda {
        private ArrayList<Contatinho> lista;

        public Agenda() {
            lista = new ArrayList<>();
        }

        public void addContatinho(Contatinho c) {
            lista.add(c);
        }

        public void ordenarLista() {
            Collections.sort(lista, Comparator.comparing(Contatinho::getNome));
        }

        public void salvarLista() {
            try (FileWriter fw = new FileWriter("contatinhos.txt")) {
                for (Contatinho c : lista) {
                    fw.write(c.toFileString() + "\n");
                }
            } catch (IOException e) {
                System.out.println("Erro ao salvar lista.");
            }
        }

        public Contatinho buscarContatinho(String nomeBuscado) {
            File arquivo = new File("contatinhos.txt");

            if (!arquivo.exists()) {
                System.out.println("O arquivo de contatinhos não existe.");
                return null;
            }

            try (Scanner sc = new Scanner(arquivo)) {
                while (sc.hasNextLine()) {
                    String linha = sc.nextLine();
                    String[] partes = linha.split("#");

                    if (partes[0].equalsIgnoreCase(nomeBuscado)) {
                        return new Contatinho(partes[0], partes[1], partes[2], partes[3]);
                    }
                }
            } catch (Exception e) {
                System.out.println("Erro ao ler arquivo.");
            }

            return null;
        }
    }

    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        agenda.addContatinho(new Contatinho("Ana", "ana@gmail.com", "99222-1111", "Amiga"));
        agenda.addContatinho(new Contatinho("Carlos", "carlos@gmail.com", "98111-2222", "Trabalho"));
        agenda.addContatinho(new Contatinho("Nick Ferreira", "nick@gmail.com", "839888888", "Professor"));

        agenda.ordenarLista();
        agenda.salvarLista();

        Contatinho c = agenda.buscarContatinho("Ana");

        if (c != null) {
            System.out.println("Encontrado: " + c);
        } else {
            System.out.println("Contatinho não encontrado.");
        }
    }
}
