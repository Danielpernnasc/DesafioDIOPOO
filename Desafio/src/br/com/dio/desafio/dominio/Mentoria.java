package br.com.dio.desafio.dominio;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Mentoria extends Conteudo {

    @Override
    public double calcularXp() {
        return XP_PADRAO + 20d; // Example XP calculation logic
    }

  

   


    private LocalDate Date; 

    public LocalDate getDate() {
        return Date;
    }
    public void setDate(LocalDate cargaHoraria) {
        this.Date = cargaHoraria;
    }

    

    @Override
    public String toString(){
        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Mentoria{" + 
        "titulo='" + getTitulo() + '\'' +
        ", descricao='" + getDescricao() + '\'' +
        ", Data=" + (Date != null ? Date.format(formato) : null) +
        '}';
    }


    public void initializeMentoria() {

        Conteudo mentoriaJava = new Mentoria();
        mentoriaJava.setTitulo("Mentoria");
        mentoriaJava.setDescricao("Descrição do cursos Inscritos");
        ((Mentoria) mentoriaJava).setDate(LocalDate.now());

        Dev aluno1 = new Dev("Daniel Silva");
        Dev aluno2 = new Dev("Ana Souza");

        aluno1.setNome("Daniel Silva");
        aluno2.setNome("Ana Souza");

        System.out.println("=== Aluno: " + aluno1.getNome() + " ===");
        System.out.println(mentoriaJava);

        System.out.println("=== Aluno: " + aluno2.getNome() + " ===");
        System.out.println(mentoriaJava);

      

    }

}
