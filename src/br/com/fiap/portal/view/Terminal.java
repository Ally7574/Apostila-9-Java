package br.com.fiap.portal.view;
import br.com.fiap.portal.model.Aluno;
import br.com.fiap.portal.model.Endereco;
import java.util.Scanner;

public class Terminal {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("informe o nome do aluno: ");
        String nome = scanner.next() + scanner.nextLine();
        System.out.println("informe o CPF do aluno: ");
        String cpf = scanner.next() + scanner.nextLine();
        System.out.println("informe a idade do aluno: ");
        int idade = scanner.nextInt();
        System.out.println("Informe o RM do aluno: ");
        int rm = scanner.nextInt();
        System.out.println("informe o curso do aluno: ");
        String curso = scanner.next() + scanner.nextLine();
        System.out.println("Informe o lougradouro do aluno: ");
        String logradouro = scanner.next() + scanner.nextLine();
        System.out.println("informe o numero do endreço: ");
        String numero = scanner.next() + scanner.nextLine();

        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setCpf(cpf);
        aluno.setIdade(idade);
        aluno.setRm(rm);
        aluno.setCurso(curso);

        Endereco endereco = new Endereco();
        endereco.setLogradouro(logradouro);
        endereco.setNumero(numero);

        System.out.println("nome: " + aluno.getNome() + " | " + "Idade: " + aluno.getIdade() + " | " + "CPF: " + aluno.getCpf());
        System.out.println("RM:" + aluno.getRm() + " | " + "Curso: " + aluno.getCurso());
        System.out.println("Endereço: " + endereco.getLogradouro() + "," + endereco.getNumero());


    }
}
