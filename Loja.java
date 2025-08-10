package Loja1;

import java.util.ArrayList;
import java.util.Scanner;

import Loja1.execoes.CarrinhoVazioException;
import Loja1.execoes.EstoqueInsuficienteException;
import Loja1.execoes.ProdutoNaoEncontradoException;

public class Loja {
    // atributos gerais
    
    String nomeDaLoja;
    int confirmar = 1;

    Scanner input = new Scanner(System.in);

    private static ArrayList<Produto> catalogo = new ArrayList<>();  // Catálogo da loja (produtos)
    private Carrinho carrinho = new Carrinho();                 // Carrinho de compras

    public void menu() {
        do { // 
            System.out.println("Você é:");
            System.out.println("1 - Vendedor");
            System.out.println("2 - Consumidor");
            System.out.print("Escolha: ");
            int tipoUsuario = input.nextInt();
            input.nextLine(); // Limpa buffer

            switch (tipoUsuario) {
                case 1:
                  // MENU VENDEDOR

                        System.out.print("Informe o nome da sua Loja: ");
                        nomeDaLoja = input.nextLine();
                        System.out.println("\n Loja: "+nomeDaLoja);
        
                    do {
                        System.out.println("\n====== MENU VENDEDOR ======");
                        System.out.println("0 - Sair");
                        System.out.println("1 - Adicionar produto");
                        System.out.println("2 - Remover estoque");
                        System.out.println("3 - Adicionar estoque");
                        System.out.println("4 - Editar produto");
                        System.out.println("5 - Ver lista de produtos");
                        System.out.print("Escolha uma opção: ");
                        int opcaovendedor = input.nextInt();

                        switch (opcaovendedor) {
                            case 0:
                                // para a execução do codigo
                                confirmar = 0;
                                System.out.println("Saindo...");
                                break;

                            case 1:
                                //Adicionar produto
                                // pega e guarda as informações dos produto atraves do vendedor
                                System.out.print("Nome do produto: ");
                                input.nextLine(); // Limpa buffer
                                String nome = input.nextLine();
                                System.out.print("Preço do produto: ");
                                double preco = input.nextDouble();
                                System.out.print("Quantidade em estoque: ");
                                int estoque = input.nextInt();
                                adicionarProdutoAoCatalogo(nome, preco, estoque);
                                break;
                            
                            case 2:
                                //Remover estoque
                                exibirLista(); // exibe os produtos cadrastados
                                // remove serta quantidade de estoque atraves do indic do produto informado pelo usuario vendedor
                                System.out.print("Digite o número do produto: ");
                                int indiceRemover = input.nextInt();
                                if (indiceRemover < 0 || indiceRemover >= catalogo.size()) {
                                    System.out.println("Índice inválido.");
                                    break;
                                }
                                Produto pRemover = catalogo.get(indiceRemover); // Pega o produto correspondente ao indice informado pelo vendedor
                                System.out.print("Quantidade a remover: ");
                                int qtdRemover = input.nextInt();
                                if (pRemover != null) {
                                    pRemover.removerEstoque(qtdRemover); // remove a quantidade informada pelo usuario
                                    System.out.println("Estoque removido com sucesso.");
                                } else {
                                    System.out.println("Produto não encontrado.");
                                }
                                break;

                            case 3:
                                //Adicionar estoque
                                exibirLista();
                                // adiciona serta quantidade de estoque atraves do nome do produto informado pelo usuario vendedor
                                System.out.print("Digite o número do produto: ");
                                int indiceAdicionar = input.nextInt();
                                if (indiceAdicionar < 0 || indiceAdicionar >= catalogo.size()) {
                                    System.out.println("Índice inválido.");
                                    break;
                                }
                                Produto pAdicionar = catalogo.get(indiceAdicionar); // Pega o produto correspondente ao indice informado pelo vendedor
                                System.out.print("Quantidade a adicionar: ");
                                int qtdAdicionar = input.nextInt();
                                if (pAdicionar != null) {
                                    pAdicionar.adicionarEstoque(qtdAdicionar);          // adiciona a quantidade informada pelo usuario
                                    System.out.println("Estoque atualizado com sucesso.");
                                } else {
                                        System.out.println("Produto não encontrado.");
                                }
                                break;

                            case 4:
                                //Editar produto
                                exibirLista();
                                System.out.print("Digite o número do produto: ");
                                int indiceEditar = input.nextInt();
                                if (indiceEditar < 0 || indiceEditar >= catalogo.size()) {
                                    System.out.println("Índice inválido.");
                                    break;
                                }
                                Produto pEditar = catalogo.get(indiceEditar);  // Pega o produto correspondente ao indice informado pelo vendedor
                                if (pEditar != null) {
                                    input.nextLine(); // Limpa buffer
                                    System.out.print("Novo nome: ");
                                    pEditar.setNome(input.nextLine()); // instancia os setters
                                    System.out.print("Novo preço: ");// para a atualiza os atributos
                                    pEditar.setPreco(input.nextDouble());// do produto
                                    System.out.print("Novo estoque: ");
                                    pEditar.setEstoque(input.nextInt());
                                    System.out.println("Produto editado com sucesso.");
                                }else {
                                    System.out.println("Produto não encontrado.");
                                }
                                break;

                            case 5:
                            //Ver lista de produtos
                                System.out.printf("\nProdutos cadastrados por: %s \n",nomeDaLoja);
                                exibirLista();
                                break;
                            default:
                                System.out.println("Opção inválida.");
                        }
                    } while (confirmar != 0);
                    break;
                case 2:
                    do {
                        // MENU CONSUMIDOR
                        System.out.println("\n====== MENU CONSUMIDOR ======");
                        System.out.println("0 - Sair");
                        System.out.println("1 - Adicionar ao carrinho");
                        System.out.println("2 - Ver carrinho");
                        System.out.println("3 - Finalizar compra");
                        System.out.print("Escolha uma opção: ");
                        int opcao = input.nextInt();

                        switch (opcao) {
                            case 0:
                            confirmar = 0;
                                System.out.println("Saindo...");
                                break;

                            case 1:// Adicionar ao carrinho
                                System.out.println("\nProdutos:");
                                exibirLista(); // Mostra os produtos com índices
                                System.out.print("Digite o número do produto: ");
                                int indice = input.nextInt();
                                if (indice < 0 || indice >= catalogo.size()) {
                                    System.out.println("Índice inválido.");
                                    break;
                                }
                                Produto produtoSelecionado = catalogo.get(indice); // Pega o produto correspondente ao indice informado pelo comsumidor

                                System.out.print("Quantidade desejada: ");
                                int quantidade = input.nextInt();

                                try {
                                    if (quantidade > produtoSelecionado.getEstoque()) {
                                        throw new EstoqueInsuficienteException("Estoque insuficiente.");
                                    }
                                    carrinho.adicionarProduto(produtoSelecionado, quantidade);
                                    produtoSelecionado.removerEstoque(quantidade);
                                    System.out.println("Produto adicionado ao carrinho.");
                                    } catch (EstoqueInsuficienteException e) {
                                        System.out.println("Erro: " + e.getMessage());
                                    }
                                break;

                            case 2:
                                //Ver carrinho
                                carrinho.exibirCarrinho(); //exibe os produtos do carrinho de compras do comsumidor
                                break;
                            case 3:
                                //Finalizar compra
                                try {
                                    finalizarCompra();
                                } catch (CarrinhoVazioException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }finally {
                                    System.out.println("Obrigado por visitar a loja!");
                                }
                                break;

                            default:
                                System.out.println("Opção inválida.");
                        }

                    } while (confirmar != 0);
                    break;
                default:
                    System.out.println("Opção inválida!!");
                    break;
            }
            confirmacao(); // pega a comfirmação do usuario
        } while (confirmar != 0);
    }
    // Adiciona produto ao catálogo da loja
    public void adicionarProdutoAoCatalogo(String nome, double preco, int estoque) {
        Produto addProduto = new Produto(nome, preco, estoque);
        catalogo.add(addProduto);
        System.out.println("\nProduto adicionado: \n" + addProduto);
    }
     // Exibe as informações do produto (se houver cadastrado)
    public void exibirLista() {
        if (catalogo.isEmpty()) {
            System.out.println("Lista de Produtos vazia.");
        } else {
            for (int i = 0; i < catalogo.size(); i++) {
                System.out.println(i + " - " + catalogo.get(i));
            }
        }
    }
     // Adiciona produto ao carrinho, verificando se existe o produto e se tem estoque suficiente
    public void adicionarAoCarrinho(int indice, int quantidade)
        throws EstoqueInsuficienteException, ProdutoNaoEncontradoException {

    Produto produto = catalogo.get(indice);

    if (quantidade > produto.getEstoque()) {
        throw new EstoqueInsuficienteException("Estoque insuficiente para: " + produto.getNome());
    }

    carrinho.adicionarProduto(produto, quantidade);
    produto.removerEstoque(quantidade);
    }
    // Finaliza a compra, se o carrinho não estiver vazio
    public void finalizarCompra() throws CarrinhoVazioException {
        if (carrinho.estaVazio()) {
            throw new CarrinhoVazioException("O carrinho está vazio!");
        }

        double total = carrinho.calcularTotal();
        System.out.println("Compra finalizada. Total: R$ " + total);
    }
    //guarda a comfirmação do usuario
    public void confirmacao(){
        System.out.println("\nDeseja continuar? 1 - Sim | 0 - Não");
        confirmar = input.nextInt();
    }
}