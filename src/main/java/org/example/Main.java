package org.example;

import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Usuario> usuarios = new ArrayList<>();
        while (true) {
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Remover usuário");
            System.out.println("4 - Sair");
            System.out.println("Escolha uma opção:");
            int opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    Usuario usuario = new Usuario();
                    System.out.println("Digite o seu nome: ");
                    scanner.nextLine();
                    usuario.nome = scanner.nextLine();
                    System.out.println("Digite a sua idade:");
                    usuario.idade = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Digite o email:");
                    usuario.email = scanner.nextLine();
                    usuarios.add(usuario);
                    System.out.println("Usuário Cadastrado com Sucesso!");
                    break;

                case 2:
                    for (Usuario u : usuarios) {
                        System.out.println("Nome: " + u.nome);
                        System.out.println("Idade: " + u.idade);
                        System.out.println("Email: " + u.email);
                        System.out.println("-------------------");
                    }
                    break;

                case 3:
                    if (usuarios.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                        break;
                    }
                    System.out.println("Usuários cadastrados:");
                    for (int i = 0; i < usuarios.size(); i++) {
                        System.out.println(i + " - " + usuarios.get(i).nome);
                    }
                    int indice;
                    while (true) {
                        System.out.println("Digite o número do usuário para remover:");
                        indice = scanner.nextInt();
                        if (indice >= 0 && indice < usuarios.size()) {
                            break;
                        } else {
                            System.out.println("Número de usuário inválido. Tente novamente.");
                        }
                    }
                    usuarios.remove(indice);
                    System.out.println("Usuário removido!");
                    break;
                case 4:
                    System.out.println("Saindo do sistema...");
                    return;
            }
        }
    }
}