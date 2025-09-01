# Desafio POO DIO - Cursos, Mentorias e Bootcamp

Este projeto é um exemplo de aplicação dos conceitos de Programação Orientada a Objetos (POO) em Java, simulando uma plataforma de cursos, mentorias e bootcamps.

## Funcionalidades

- Cadastro de **Cursos** com título, descrição e carga horária.
- Cadastro de **Mentorias** com título, descrição e data.
- Criação de **Bootcamps** que agrupam cursos e mentorias.
- Cadastro de **Devs (alunos)**, inscrição em bootcamps e progressão nos conteúdos.
- Cálculo de XP conforme conteúdos concluídos.

## Estrutura de Classes

- `Conteudo` (classe abstrata)
  - `Curso`
  - `Mentoria`
- `Bootcamp`
- `Dev`
- `INomeavel` (interface para entidades com nome)

## Exemplo de Uso

```java
Curso cursoJava = new Curso();
cursoJava.setTitulo("Curso Java");
cursoJava.setDescricao("Aprenda Java do zero");
cursoJava.setCargaHoraria(60);

Mentoria mentoriaJava = new Mentoria();
mentoriaJava.setTitulo("Mentoria Java");
mentoriaJava.setDescricao("Tira-dúvidas sobre Java");
mentoriaJava.setDate(LocalDate.now());

Bootcamp bootcamp = new Bootcamp();
bootcamp.setNome("Bootcamp Java Developer");
bootcamp.setDescricao("Formação completa em Java");
bootcamp.getConteudos().add(cursoJava);
bootcamp.getConteudos().add(mentoriaJava);

Dev dev = new Dev("Daniel Silva");
dev.inscreverBootcamp(bootcamp);
dev.progredir();

System.out.println("Conteúdos Inscritos: " + dev.getConteudosInscritos());
System.out.println("Conteúdos Concluídos: " + dev.getConteudosConcluidos());
System.out.println("XP: " + dev.calcularTotalXp());