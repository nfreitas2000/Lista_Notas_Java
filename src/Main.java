import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Aluno a = new Aluno();

        List<Aluno> alunosInserir = new ArrayList<Aluno>();

        alunosInserir.add(new Aluno(a.leitorNome(), a.leitorNota(), a.leitorNota()));
        alunosInserir.add(new Aluno(a.leitorNome(), a.leitorNota(), a.leitorNota()));
        alunosInserir.add(new Aluno(a.leitorNome(), a.leitorNota(), a.leitorNota()));

        for (Aluno item: alunosInserir){
            System.out.println("======================================");
            System.out.println("Nome: " + item.getNome());
            System.out.println("Nota 1: " + item.getNota1());
            System.out.println("Nota 2: " + item.getNota2());
        }
    }
}