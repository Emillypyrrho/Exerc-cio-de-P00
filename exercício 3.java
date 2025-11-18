import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class AgendaCompleta {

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
                System.out.println("Lista salva com sucesso!");
            } catch (IOException e) {
                System.out.println("Erro ao salvar lista.");
            }
        }
    }

    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        agenda.addContatinho(new Contatinho("Nick Ferreira", "nick@gmail.com", "839888888", "Professor"));
        agenda.addContatinho(new Contatinho("Ana", "ana@gmail.com", "99222-1111", "Amiga"));
        agenda.addContatinho(new Contatinho("Carlos", "carlos@gmail.com", "98111-2222", "Trabalho"));

        agenda.ordenarLista();

        agenda.salvarLista();
    }
}
