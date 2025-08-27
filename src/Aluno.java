import java.util.Scanner;

public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;

    public Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public Aluno() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public String leitorNome(){
        Scanner sc = new Scanner(System.in);
            System.out.print("Digite o nome do aluno: ");
            String name = sc.nextLine();
        return name;
    }

    public double leitorNota() {
        Scanner sc = new Scanner(System.in);
        double nota;
            while (true){
                System.out.print("Digite a nota do aluno: ");
                try {
                    nota = Double.parseDouble(sc.nextLine());
                    if (nota < 0) {
                        throw new ExceptionLowerZero();
                    }
                    if (nota > 10) {
                        throw new ExceptionHigherTen();
                    }
                    break;
                } catch (ExceptionLowerZero e) {
                    System.out.println(e.getMessage());
                } catch (ExceptionHigherTen e) {
                    System.out.println(e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Valor inserido inválido!");
                    System.out.println(e.getMessage());
                }
            }
        return nota;
    }
}
