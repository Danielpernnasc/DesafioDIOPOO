
package br.com.dio.desafio.dominio;
public class Curso extends Conteudo {

   @Override
   public double calcularXp() {
       return XP_PADRAO * cargaHoraria;
   }


   private int cargaHoraria;

   public int getCargaHoraria() {
       return cargaHoraria;
   }
   public void setCargaHoraria(int cargaHoraria) {
       this.cargaHoraria = cargaHoraria;
   }

   @Override
   public String toString() {
      return "Curso{" +
            "titulo='" + getTitulo() + '\'' +
            ", descricao='" + getDescricao() + '\'' +
            ", cargaHoraria=" + cargaHoraria +
            '}';
   }


   public void initializeCursoJAVA() {
       Conteudo cursoJAVA_Daniel = new Curso();
       Conteudo cursoJAVA_Ana = new Curso();
       Dev aluno1 = new Dev();
       Dev aluno2 = new Dev();


       cursoJAVA_Daniel.setTitulo("Curso Java");
       cursoJAVA_Daniel.setDescricao("Descrição do curso Java");
       ((Curso) cursoJAVA_Daniel).setCargaHoraria(60);

       cursoJAVA_Ana.setTitulo("Curso Java");
       cursoJAVA_Ana.setDescricao("Descrição do curso Java");
       ((Curso) cursoJAVA_Ana).setCargaHoraria(40);

       aluno1.setNome("Daniel Silva");
       aluno2.setNome("Ana Souza");
     
       Bootcamp bootcampDaniel = new Bootcamp();
       Bootcamp bootcampAna = new Bootcamp();

       bootcampDaniel.setNome("Bootcamp Java Developer");
       bootcampDaniel.setDescricao("Descrição do Bootcamp Java Developer");
       bootcampDaniel.getConteudos().add(cursoJAVA_Daniel);

       bootcampAna.setNome("Bootcamp Java Developer");
       bootcampAna.setDescricao("Descrição do Bootcamp Java Developer");
       bootcampAna.getConteudos().add(cursoJAVA_Ana);


       aluno1.inscreverBootcamp(bootcampDaniel);
       aluno2.inscreverBootcamp(bootcampAna);

       System.out.println("=== Aluno: " + aluno1.getNome() + " ===");
       System.out.println(cursoJAVA_Daniel);
       aluno1.progredir();
       System.out.println("Conteúdos Inscritos: " + aluno1.getConteudosInscritos());
       System.out.println("Conteúdos Concluídos: " + aluno1.getConteudosConcluidos());
       System.out.println("XP: " + aluno1.calcularTotalXp());
 

       System.out.println("=== Aluno: " + aluno2.getNome() + " ===");
       System.out.println(cursoJAVA_Ana);
       aluno2.progredir();
       System.out.println("Conteúdos Inscritos: " + aluno2.getConteudosInscritos());
       System.out.println("Conteúdos Concluídos: " + aluno2.getConteudosConcluidos());
       System.out.println("XP: " + aluno2.calcularTotalXp());

    //    Conteudo curso2 = new Curso();
    //    curso2.setTitulo("Curso CSharp");
    //    curso2.setDescricao("Descrição do curso CSharp");
    //    ((Curso)curso2).setCargaHoraria(60);
    //    System.out.println(curso2);
   }


   public void initializeCursoCSharp() {
    //   Conteudo cursoCSharp = new Curso();
    //   cursoCSharp.setTitulo("Curso C#");
    //   cursoCSharp.setDescricao("Descrição do curso C#");
    //   ((Curso) cursoCSharp).setCargaHoraria(60);
    //   System.out.println(cursoCSharp);

    Conteudo cursoCSharp_Maria = new Curso();
    Conteudo cursoCSharp_Joao = new Curso();
    Dev aluno3 = new Dev();
    Dev aluno4 = new Dev();


    cursoCSharp_Maria.setTitulo("Curso C#");
    cursoCSharp_Maria.setDescricao("Descrição do curso C#");
    ((Curso) cursoCSharp_Maria).setCargaHoraria(60);

    cursoCSharp_Joao.setTitulo("Curso C#");
    cursoCSharp_Joao.setDescricao("Descrição do curso C#");
    ((Curso) cursoCSharp_Joao).setCargaHoraria(50);


    aluno3.setNome("Maria Oliveira");
    aluno4.setNome("João Pereira");

    Bootcamp bootcampMaria = new Bootcamp();
    Bootcamp bootcampJoao = new Bootcamp();

    bootcampMaria.setNome("Bootcamp C# Developer");
    bootcampMaria.setDescricao("Descrição do Bootcamp C# Developer");
    bootcampMaria.getConteudos().add(cursoCSharp_Maria);


    bootcampJoao.setNome("Bootcamp C# Developer");
    bootcampJoao.setDescricao("Descrição do Bootcamp C# Developer");
    bootcampJoao.getConteudos().add(cursoCSharp_Joao);

    aluno3.inscreverBootcamp(bootcampMaria);
    aluno4.inscreverBootcamp(bootcampJoao);

    System.out.println("=== Aluno: " + aluno3.getNome() + " ===");
    System.out.println(cursoCSharp_Maria);
    aluno3.progredir();
    System.out.println("Conteúdos Inscritos: " + aluno3.getConteudosInscritos());
    System.out.println("Conteúdos Concluídos: " + aluno3.getConteudosConcluidos());
    System.out.println("XP: " + aluno3.calcularTotalXp());


    System.out.println("=== Aluno: " + aluno4.getNome() + " ===");
    System.out.println(cursoCSharp_Joao);
    aluno4.progredir();
    System.out.println("Conteúdos Inscritos: " + aluno4.getConteudosInscritos());
    System.out.println("Conteúdos Concluídos: " + aluno4.getConteudosConcluidos());
    System.out.println("XP: " + aluno4.calcularTotalXp());




   }



}
