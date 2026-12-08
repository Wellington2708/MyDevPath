package mydevpath;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Fornecedor;
import model.Produto;

public class MyDevPath {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        List<Fornecedor> listaFornecedores = new ArrayList<>();
        List<Produto> listaProdutos = new ArrayList<>();

        int opcao = 0;

        System.out.println("=========================================");
        System.out.println("   BEM-VINDO AO SISTEMA MYDEVPATH        ");
        System.out.println("=========================================");

        while (opcao != 4) {
            System.out.println("\n--- MENU PRINCIPAL  ---");
            System.out.println("1 - Cadastrar Fornecedor");
            System.out.println("2 - Cadastrar Produto Digital");
            System.out.println("3 - Listar Produtos Cadastrados");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("\n--- NOVO CADASTRO DE FORNECEDOR ---");
                    int idForn = listaFornecedores.size() + 1;
                    
                    System.out.print("Nome do Fornecedor: ");
                    String nomeForn = scanner.nextLine();
                    
                    System.out.print("CPF ou CNPJ: ");
                    String cpfCnpj = scanner.nextLine();
                    
                    System.out.print("E-mail do Fornecedor: ");
                    String emailForn = scanner.nextLine();

                    Fornecedor novoFornecedor = new Fornecedor(idForn, nomeForn, cpfCnpj, emailForn);
                    listaFornecedores.add(novoFornecedor);
                    
                    System.out.println("\n[SUCESSO] Fornecedor cadastrado com ID: " + idForn);
                    break;

                case 2:
                    System.out.println("\n--- NOVO CADASTRO DE PRODUTO ---");
                    int idProd = listaProdutos.size() + 1;
                    
                    System.out.print("Nome do Produto: ");
                    String nomeProd = scanner.nextLine();
                    
                    System.out.print("Categoria (ex: Educação, Software, E-book): ");
                    String categoria = scanner.nextLine();
                    
                    System.out.print("Autor do Produto: ");
                    String autor = scanner.nextLine();

                    System.out.print("Nome do Fornecedor: ");
                    String nomeFornecedor = scanner.nextLine();

                    Fornecedor fornecedorDigitado = new Fornecedor();
                    fornecedorDigitado.setNomeFornecedor(nomeFornecedor);

                    Produto novoProduto = new Produto(idProd, nomeProd, categoria, autor, fornecedorDigitado);
                    listaProdutos.add(novoProduto);
                    
                    System.out.println("\n Produto cadastrado com sucesso!");
                    break;

                case 3:
                    System.out.println("\n--- CATÁLOGO DE PRODUTOS MYDEVPATH ---");
                    if (listaProdutos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                    } else {
                        for (Produto p : listaProdutos) {
                            System.out.println(p.exibirDados());
                        }
                    }
                    break;

                case 4:
                    System.out.println("\nEncerrando o sistema MyDevPath...");
                    break;

                default:
                    System.out.println("\n[ERRO] Opção inválida! Tente novamente.");
            }
        }
        
        scanner.close();
    }
}