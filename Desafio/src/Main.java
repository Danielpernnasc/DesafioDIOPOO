import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;
import java.time.LocalDate;

import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Conteudo; // Ensure Conteudo is imported if it exists in the package

public class Main {
    public static void main(String[] args) throws Exception {
        // Curso cursojava = new Curso(); || // Conteudo cursojava = new Curso();
        // cursojava.setTitulo("Curso Java");
        // cursojava.setDescricao("Descrição do curso Java");
        // cursojava.setCargaHoraria(60) || 
        //((Curso)cursojava).setCargaHoraria(60);

       

        // Conteudo curso2 = new Curso();
        // curso2.setTitulo("Curso C#");
        // curso2.setDescricao("Descrição do curso C#");
        // ((Curso) curso2).setCargaHoraria(60);


        // Conteudo mentoriaJava = new Mentoria();
        // Conteudo mentoriaCsharp = new Mentoria();
     


    //     mentoriaJava.setTitulo("Mentoria de Java");
    //     mentoriaJava.setDescricao("Descrição da mentoria de Java");
    //    ((Mentoria) mentoriaJava).setDate(LocalDate.now());

    //     mentoriaCsharp.setTitulo("Mentoria de C#");
    //     mentoriaCsharp.setDescricao("Descrição da mentoria de C#");
    //     ((Mentoria) mentoriaCsharp).setDate(LocalDate.now());

        //System.out.println(curso1);
    


        //System.out.println(curso2);

        // Conteudo cursoCSharp = new Curso();
        // ((Curso) cursoCSharp).initializeCurso();

        // Conteudo mentoriaJava = new Mentoria();
        // ((Mentoria) mentoriaJava).initializeMentoria();

        // Conteudo mentoriaCsharp = new Mentoria();
        // ((Mentoria) mentoriaCsharp).initializeMentoria();

        //System.out.println(mentoriaJava);
        //System.out.println(mentoriaCsharp);


        // Conteudo conteudo = new Conteudo();
        // conteudo.oqueContemCursos();
        // conteudo.oqueContemMentoria();
        // Removed invalid method call as it is undefined in the Conteudo class
        
        
        Conteudo cursoJava = new Curso();
        ((Curso) cursoJava).initializeCursoJAVA();

        Conteudo cursoCSharp = new Curso();
        ((Curso) cursoCSharp).initializeCursoCSharp();


        Conteudo mentoria = new Mentoria();
        ((Mentoria) mentoria).initializeMentoria();




    }
}


