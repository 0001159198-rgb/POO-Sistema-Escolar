public class Aluno {

    // ===== Atributos privados =====
    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;

    // ===== Construtor =====
    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    // ===== Getters e Setters =====
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public boolean isMatriculado() {
        return matriculado;
    }

    public void setMatriculado(boolean matriculado) {
        this.matriculado = matriculado;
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

    // ===== Métodos comportamentais =====

    // Matricular aluno
    public void matricular() {
        if (!this.matriculado) {
            this.matriculado = true;
            System.out.println("Aluno matriculado com sucesso!");
        } else {
            System.out.println("Aluno já está matriculado.");
        }
    }

    // Cancelar matrícula
    public void cancelarMatricula() {
        if (this.matriculado) {
            this.matriculado = false;
            System.out.println("Matrícula cancelada.");
        } else {
            System.out.println("Aluno já está com matrícula inativa.");
        }
    }

    // Verificar maioridade
    public void verificarMaioridade() {
        if (this.idade >= 18) {
            System.out.println("Aluno é maior de idade e pode participar de cursos noturnos.");
        } else {
            System.out.println("Aluno é menor de idade.");
        }
    }

    // Cadastrar notas
    public void cadastrarNotas(double n1, double n2) {
        this.nota1 = n1;
        this.nota2 = n2;
        System.out.println("Notas cadastradas com sucesso!");
    }

    // Calcular média
    public double calcularMedia() {
        if (nota1 == 0.0 && nota2 == 0.0) {
            System.out.println("Notas ainda não cadastradas.");
            return 0.0;
        } else {
            return (nota1 + nota2) / 2;
        }
    }

    // Verificar aprovação
    public void verificarAprovacao() {
        if (nota1 == 0.0 && nota2 == 0.0) {
            System.out.println("Notas não cadastradas.");
            return;
        }

        double media = calcularMedia();
        if (media >= 6.0) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }

    // Exibir informações completas do aluno
    public void exibirInformacoes() {
        System.out.println("===== INFORMAÇÕES DO ALUNO =====");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matrícula ativa: " + (matriculado ? "Sim" : "Não"));
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);

        if (nota1 != 0.0 || nota2 != 0.0) {
            System.out.println("Média: " + calcularMedia());
        } else {
            System.out.println("Média: - (notas não cadastradas)");
        }

        System.out.println("================================");
    }
}
