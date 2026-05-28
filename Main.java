//  PROJETO BIBLIOTECA  29/05 //

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

//  DADOS INICIAIS  //

        ArrayList<String> titulos = new ArrayList<>();
        ArrayList<String> autores = new ArrayList<>();
        ArrayList<Integer> status = new ArrayList<>();
        ArrayList<String> locatarios = new ArrayList<>();
        ArrayList<Integer> prazos = new ArrayList<>();

// Livro 1
        titulos.add("O Anticristo");
        autores.add("F. Nietzsche");
        status.add(0); // disponível
        locatarios.add("");
        prazos.add(0);

// Livro 2
        titulos.add("O Pequeno Príncipe");
        autores.add("Antoine de Saint-Exupéry");
        status.add(0); // disponível
        locatarios.add("");
        prazos.add(0);

// Livro 3
        titulos.add("O Cavaleiro Preso na Armadura");
        autores.add("Robert Fisher");
        status.add(0); // disponível
        locatarios.add("");
        prazos.add(0);

// Livro 4
        titulos.add("O Principe");
        autores.add(" Nicolau Maquiavel");
        status.add(0); // disponível
        locatarios.add("");
        prazos.add(0);

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1 - Adicionar Livro");
            System.out.println("2 - Pesquisar Livro");
            System.out.println("3 - Emprestimo");
            System.out.println("4 - Devolucao");
            System.out.println("5 - Listar Livros");
            System.out.println("6 - Excluir Livro");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

// ADICIONAR LIVRO //
                case 1:

                    System.out.print("Titulo: ");
                    String novoTitulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String novoAutor = sc.nextLine();

                    if (novoTitulo.isEmpty() || novoAutor.isEmpty()) {

                        System.out.println("Preencha todos os campos!");

                    } else {

                        titulos.add(novoTitulo);
                        autores.add(novoAutor);

                        status.add(0);
                        locatarios.add("");
                        prazos.add(0);

                        System.out.println("Livro cadastrado!");
                    }

                    break;

//  PESQUISAR  //
                case 2:

                    System.out.print("Digite o título: ");
                    String busca = sc.nextLine();

                    boolean encontrado = false;

                    for (int i = 0; i < titulos.size(); i++) {

                        if (titulos.get(i).equalsIgnoreCase(busca)) {

                            System.out.println("\nTitulo: " + titulos.get(i));
                            System.out.println("Autor: " + autores.get(i));

                            if (status.get(i) == 0) {
                                System.out.println("Status: Disponível");
                            } else {
                                System.out.println("Status: Emprestado");
                                System.out.println("Locatario: " + locatarios.get(i));
                            }

                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Livro nao encontrado!");
                    }

                    break;

// EMPRÉSTIMO //
                case 3:

                    System.out.print("Titulo: ");
                    String tituloEmprestimo = sc.nextLine();

                    System.out.print("Usuario: ");
                    String usuario = sc.nextLine();

                    boolean livroEncontrado = false;

                    for (int i = 0; i < titulos.size(); i++) {

                        if (titulos.get(i).equalsIgnoreCase(tituloEmprestimo)) {

                            livroEncontrado = true;

                            if (status.get(i) == 1) {

                                System.out.println("Livro já emprestado!");
                                break;
                            }

                            int contador = 0;

                            for (String nome : locatarios) {

                                if (nome.equalsIgnoreCase(usuario)) {
                                    contador++;
                                }
                            }

                            if (contador >= 3) {

                                System.out.println("Usuario atingiu limite!");
                                break;
                            }

                            status.set(i, 1);
                            locatarios.set(i, usuario);
                            prazos.set(i, 7);

                            System.out.println("Emprestimo realizado!");
                            break;
                        }
                    }

                    if (!livroEncontrado) {
                        System.out.println("Livro nao encontrado!");
                    }

                    break;

// DEVOLUÇÃO //
                case 4:

                    System.out.print("Título: ");
                    String tituloDevolucao = sc.nextLine();

                    boolean devolvido = false;

                    for (int i = 0; i < titulos.size(); i++) {

                        if (titulos.get(i).equalsIgnoreCase(tituloDevolucao)) {

                            devolvido = true;

                            System.out.print("Quantos dias passaram? ");
                            int dias = sc.nextInt();
                            sc.nextLine();

                            int prazo = prazos.get(i);

                            if (dias > prazo) {

                                double multa = (dias - prazo) * 2;

                                System.out.println("Multa: R$ " + multa);
                            }

                            status.set(i, 0);
                            locatarios.set(i, "");
                            prazos.set(i, 0);

                            System.out.println("Livro devolvido!");
                        }
                    }

                    if (!devolvido) {
                        System.out.println("Livro nao encontrado!");
                    }

                    break;

// LISTAR //
                case 5:

                    if (titulos.isEmpty()) {

                        System.out.println("Nenhum livro cadastrado!");

                    } else {

                        for (int i = 0; i < titulos.size(); i++) {

                            System.out.println("\nID: " + i);
                            System.out.println("Título: " + titulos.get(i));
                            System.out.println("Autor: " + autores.get(i));

                            if (status.get(i) == 0) {

                                System.out.println("Status: Disponvel");

                            } else {

                                System.out.println("Status: Emprestado");
                                System.out.println("Locatário: " + locatarios.get(i));
                                System.out.println("Prazo: " + prazos.get(i) + " dias");
                            }
                        }
                    }

                    break;

// EXCLUIR //
                case 6:

                    System.out.print("Título: ");
                    String tituloExcluir = sc.nextLine();

                    boolean removido = false;
                    for (int i = 0; i < titulos.size(); i++) {

                        if (titulos.get(i).equalsIgnoreCase(tituloExcluir)) {

                            if (status.get(i) == 1) {

                                System.out.println("Livro emprestado!");
                                break;
                            }

                            titulos.remove(i);
                            autores.remove(i);
                            status.remove(i);
                            locatarios.remove(i);
                            prazos.remove(i);

                            System.out.println("Livro removido!");
                            removido = true;

                            break;
                        }
                    }

                    if (!removido) {
                        System.out.println("Livro não encontrado!");
                    }

                    break;

// SAIR //
                case 0:

                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}