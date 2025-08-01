package chatbotbebidas;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		// Scanners
		Scanner int_scanner = new Scanner(System.in);
		Scanner str_scanner = new Scanner(System.in);

		// Listas
		ArrayList<String> cervejas = new ArrayList<>();
		ArrayList<Double> precos_cervejas = new ArrayList<>();

		ArrayList<String> destilados = new ArrayList<>();
		ArrayList<Double> precos_destilados = new ArrayList<>();

		ArrayList<String> vinhos = new ArrayList<>();
		ArrayList<Double> precos_vinhos = new ArrayList<>();

		ArrayList<String> drinks = new ArrayList<>();
		ArrayList<Double> precos_drinks = new ArrayList<>();

		ArrayList<String> carrinho = new ArrayList<>();

		// Produtos
		cervejas.add("Skol");
		cervejas.add("Heineken");
		cervejas.add("Brahma");
		cervejas.add("Itaipava");
		cervejas.add("Antártica");
		precos_cervejas.add(3.39);
		precos_cervejas.add(5.49);
		precos_cervejas.add(3.59);
		precos_cervejas.add(2.99);
		precos_cervejas.add(2.98);

		destilados.add("Ypióca Lima Limão");
		destilados.add("Jack Daniels");
		destilados.add("Red Label");
		destilados.add("Absolut");
		destilados.add("Sminorff");
		precos_destilados.add(47.99);
		precos_destilados.add(159.69);
		precos_destilados.add(93.63);
		precos_destilados.add(127.58);
		precos_destilados.add(41.70);

		vinhos.add("Campo Largo");
		vinhos.add("Quinta do Morgado");
		vinhos.add("São Braz");
		vinhos.add("O Gaúcho");
		vinhos.add("Foye");
		precos_vinhos.add(16.0);
		precos_vinhos.add(19.71);
		precos_vinhos.add(8.49);
		precos_vinhos.add(13.42);
		precos_vinhos.add(50.39);

		drinks.add("Caipirinha");
		drinks.add("Por do Sol");
		drinks.add("Sangria");
		drinks.add("Cosmopolitan");
		drinks.add("Negroni");
		precos_drinks.add(20.05);
		precos_drinks.add(22.50);
		precos_drinks.add(192.16);
		precos_drinks.add(45.0);
		precos_drinks.add(220.0);

		double preco_total = 0;
		System.out.print("Mensagem: ");
		String mensagem = str_scanner.nextLine();
		while (true) {
			System.out.println("\n\n");
			System.out.println("------------------------------------");
			System.out.println("Olá! Seja bem-vindo ao atendimento \nda Adega Morte Certa");
			System.out.println("------------------------------------");
			System.out.println("[1] Catálogo");
			System.out.println("[2] Carrinho");
			System.out.println("[3] Pagamento");
			System.out.println("[4] Suporte");
			System.out.println("[5] Sair");
			System.out.println("------------------------------------");
			System.out.print("Opção: ");
			int opcao = int_scanner.nextInt();
			int_scanner.nextLine();
			System.out.println("------------------------------------");

			if (opcao == 1) {
				while (true) {
					System.out.println("\n\n");
					System.out.println("------------------------------------");
					System.out.println("\tCategorias");
					System.out.println("------------------------------------");
					System.out.println("[1] Cervejas");
					System.out.println("[2] Destilados");
					System.out.println("[3] Vinhos");
					System.out.println("[4] Drinks");
					System.out.println("[5] Sair");
					System.out.println("------------------------------------");
					System.out.print("Opção: ");
					opcao = int_scanner.nextInt();
					int_scanner.nextLine();

					if (opcao == 1) {
						while (true) {
							System.out.println("\n\n");
							System.out.println("------------------------------------");
							System.out.println("Nome \t\tPreço");
							int contador = 1;
							for (String cerveja : cervejas) {
								System.out.printf("[%d] %s \t\t- \tR$%.2f\n", contador, cerveja,
										precos_cervejas.get(contador - 1));
								contador++;
							}
							System.out.printf("[%d] Sair\n", cervejas.size() + 1);
							System.out.println("------------------------------------");
							System.out.print("Opção: ");
							opcao = int_scanner.nextInt();

							if (opcao == cervejas.size() + 1) {
								break;
							}

							else if (opcao > cervejas.size() + 1 || opcao < 1) {
								System.out.println("Opção Inválida");
							}

							else {
								System.out.print("Quantidade: ");
								int quant = int_scanner.nextInt();

								preco_total = preco_total + (quant * precos_cervejas.get(opcao - 1));

								String item = String.format("%dx %s", quant, cervejas.get(opcao - 1));
								carrinho.add(item);

								System.out.print("Aperte enter para continuar");
								str_scanner.nextLine();
							}

						}

					} else if (opcao == 2) {
						while (true) {
							System.out.println("\n\n");
							System.out.println("------------------------------------");
							System.out.println("Nome \t\tPreço");
							int contador = 1;
							for (String destilado : destilados) {
								System.out.printf("[%d] %s \t- \tR$%.2f\n", contador, destilado,
										precos_destilados.get(contador - 1));
								contador++;
							}
							System.out.printf("[%d] Sair\n", destilados.size() + 1);
							System.out.println("------------------------------------");
							System.out.print("Opção: ");
							opcao = int_scanner.nextInt();

							if (opcao == destilados.size() + 1) {
								break;
							}

							else if (opcao > destilados.size() + 1 || opcao < 1) {
								System.out.println("Opção Inválida");
							}

							else {
								System.out.print("Quantidade: ");
								int quant = int_scanner.nextInt();

								preco_total = preco_total + (quant * precos_destilados.get(opcao - 1));

								String item = String.format("%dx %s", quant, destilados.get(opcao - 1));
								carrinho.add(item);

								System.out.print("Aperte enter para continuar");
								str_scanner.nextLine();
							}
						}
					} else if (opcao == 3) {
						while (true) {
							System.out.println("\n\n");
							System.out.println("------------------------------------");
							System.out.println("Nome \t\tPreço");
							int contador = 1;
							for (String vinho : vinhos) {
								System.out.printf("[%d] %s \t- \tR$%.2f\n", contador, vinho,
										precos_vinhos.get(contador - 1));
								contador++;
							}
							System.out.printf("[%d] Sair\n", vinhos.size() + 1);
							System.out.println("------------------------------------");
							System.out.print("Opção: ");
							opcao = int_scanner.nextInt();

							if (opcao == vinhos.size() + 1) {
								break;
							}

							else if (opcao > vinhos.size() + 1 || opcao < 1) {
								System.out.println("Opção Inválida");
							}

							else {
								System.out.print("Quantidade: ");
								int quant = int_scanner.nextInt();

								preco_total = preco_total + (quant * precos_vinhos.get(opcao - 1));
								String item = String.format("%dx %s", quant, vinhos.get(opcao - 1));
								carrinho.add(item);

								System.out.print("Aperte enter para continuar");
								str_scanner.nextLine();
							}
						}
					}

					else if (opcao == 4) {
						while (true) {
							System.out.println("\n\n");
							System.out.println("------------------------------------");
							System.out.println("Nome \t\tPreço");
							int contador = 1;
							for (String drink : drinks) {
								System.out.printf("[%d] %s \t- \tR$%.2f\n", contador, drink,
										precos_drinks.get(contador - 1));
								contador++;
							}
							System.out.printf("[%d] Sair\n", drinks.size() + 1);
							System.out.println("------------------------------------");
							System.out.print("Opção: ");
							opcao = int_scanner.nextInt();

							if (opcao == drinks.size() + 1) {
								break;
							}

							else if (opcao > drinks.size() + 1 || opcao < 1) {
								System.out.println("Opção Inválida");
							}

							else {
								System.out.print("Quantidade: ");
								int quant = int_scanner.nextInt();

								preco_total = preco_total + (quant * precos_drinks.get(opcao - 1));

								String item = String.format("%dx %s", quant, drinks.get(opcao - 1));
								carrinho.add(item);

								System.out.print("Aperte enter para continuar");
								str_scanner.nextLine();
							}
						}
					}

					else if (opcao == 5) {
						break;
					}

					else {
						System.out.println("Opção Inválida");
					}
				}
			}

			else if (opcao == 2) {
				System.out.println("\n\n");
				System.out.println("------------------------------------");
				System.out.println("Carrinho");
				System.out.println("------------------------------------");
				for (String item : carrinho) {
					System.out.println(item);
				}
				System.out.println("------------------------------------");
				System.out.printf("Preço Total: R$%.2f\n", preco_total);

				System.out.print("Aperte enter para sair");
				str_scanner.nextLine();
			}

			else if (opcao == 3) {
				System.out.println("\n\n");
				System.out.println("------------------------------------");
				System.out.println("Carrinho");
				System.out.println("------------------------------------");
				for (String item : carrinho) {
					System.out.println(item);
				}
				System.out.println("------------------------------------");
				System.out.printf("SubTotal: R$%.2f\n", preco_total);
				System.out.println("------------------------------------");

				System.out.print("Informe seu bairro:");
				
				String bairro = str_scanner.nextLine();

				double preco_final = 0;
				
				if (bairro.equalsIgnoreCase("Vila Velha") || bairro.equalsIgnoreCase("Jardim Guanabara")
						|| bairro.equalsIgnoreCase("Barra do Ceará") || bairro.equalsIgnoreCase("Cristo Redentor")
						|| bairro.equalsIgnoreCase("Pirambu") || bairro.equalsIgnoreCase("Carlito Pamplona")
						|| bairro.equalsIgnoreCase("Jacarecanga") || bairro.equalsIgnoreCase("Jardim Iracema")
						|| bairro.equalsIgnoreCase("Floresta") || bairro.equalsIgnoreCase("Álvaro Weyne")) {
					System.out.println("Frete: R$15");
					preco_final = preco_total + 15;

				} else if (bairro.equalsIgnoreCase("Centro") || bairro.equalsIgnoreCase("Praia de Iracema")
						|| bairro.equalsIgnoreCase("Benfica") || bairro.equalsIgnoreCase("Fátima")
						|| bairro.equalsIgnoreCase("Aldeota") || bairro.equalsIgnoreCase("Meireles")
						|| bairro.equalsIgnoreCase("Papicu") || bairro.equalsIgnoreCase("Varjota")
						|| bairro.equalsIgnoreCase("Mucuripe")) {
					System.out.println("Frete: R$12");
					preco_final = preco_total + 12;

				} else if (bairro.equalsIgnoreCase("Messejana") || bairro.equalsIgnoreCase("Barroso")
						|| bairro.equalsIgnoreCase("Aerolândia") || bairro.equalsIgnoreCase("Parangaba")
						|| bairro.equalsIgnoreCase("Cajazeiras")) {
					System.out.println("Frete: R$10");
					preco_final = preco_total + 10;

				} else if (bairro.equalsIgnoreCase("Mondubim") || bairro.equalsIgnoreCase("Jangurussu")
						|| bairro.equalsIgnoreCase("Conjunto Esperança") || bairro.equalsIgnoreCase("Canindezinho")) {
					System.out.println("Frete: R$14");
					preco_final = preco_total + 14;

				} else if (bairro.equalsIgnoreCase("Conjunto Ceará") || bairro.equalsIgnoreCase("Genibaú")
						|| bairro.equalsIgnoreCase("Granja Lisboa") || bairro.equalsIgnoreCase("Granja Portugal")) {
					System.out.println("Frete: R$13");
					preco_final = preco_total + 13;

				} else if (bairro.equalsIgnoreCase("José Walter") || bairro.equalsIgnoreCase("Parque Santa Rosa")
						|| bairro.equalsIgnoreCase("Carlito Pamplona")) {
					System.out.println("Frete: R$11");
					preco_final = preco_total + 11;

				} else if (bairro.equalsIgnoreCase("Lagoa Redonda") || bairro.equalsIgnoreCase("Cajazeiras")
						|| bairro.equalsIgnoreCase("Sapiranga") || bairro.equalsIgnoreCase("Edson Queiroz")) {
					System.out.println("Frete: R$9");
					preco_final = preco_total + 9;

				} else if (bairro.equalsIgnoreCase("Siqueira") || bairro.equalsIgnoreCase("Parque São José")) {
					System.out.println("Frete: R$10");
					preco_final = preco_total + 10;

				} else if (bairro.equalsIgnoreCase("Antônio Bezerra") || bairro.equalsIgnoreCase("Padre Andrade")
						|| bairro.equalsIgnoreCase("Bonsucesso")) {
					System.out.println("Frete: R$16");
					preco_final = preco_total + 16;

				} else if (bairro.equalsIgnoreCase("Maraponga") || bairro.equalsIgnoreCase("Parangaba")) {
					System.out.println("Frete: R$12");
					preco_final = preco_total + 12;

				} else if (bairro.equalsIgnoreCase("Cocó") || bairro.equalsIgnoreCase("Cidade 2000")) {
					System.out.println("Frete: R$8");
					preco_final = preco_total + 8;

				} else if (bairro.equalsIgnoreCase("Passaré") || bairro.equalsIgnoreCase("Castelão")) {
					System.out.println("Frete: R$9");
					preco_final = preco_total + 9;

				}else {
					System.out.println("Erro");
				}

				System.out.printf("Total: R$%.2f\n", preco_final);
				System.out.print("Aperte enter para pagar ou 9 para sair");
				String escolha = str_scanner.nextLine();

				if (escolha.equals("9")) {
				}

				else if (escolha.equals("")) {
					while (true) {
						System.out.println("------------------------------------");
						System.out.println("[1] Pix");
						System.out.println("[2] Crédito");
						System.out.println("[3] Débito");
						System.out.println("[4] Sair");
						System.out.println("------------------------------------");
						System.out.print("Opção: ");
						opcao = str_scanner.nextInt();

						if (opcao == 1) {
							System.out.println("Gerando chave pix...");

							try {
								Thread.sleep(4000);
							} catch (Exception e) {
								System.out.println("Foi interrompido.");
							}

							System.out.println(
									"00020126360014BR.GOV.BCB.PIX0114+55999999999995204000053039865802BR5909Blablabla6009Fortaleza62070503***63046F8E");
							System.out.println("Copie e cole esse código no seu banco");

							System.out.print("Aperte enter para sair");
							str_scanner.next();
							break;
						}

						else if (opcao == 2) {
							System.out.println("Sinceramente? Não aguento mais");
						}

						else if (opcao == 3) {
							System.out.println("Não aguento mais pt.2");
						}

						else if (opcao == 4) {
							break;
						}

						else {
							System.out.println("Opção Inválida");
						}
					}

				}
			}

			else if (opcao == 4) {
				System.out.println("Email: ");
				str_scanner.nextLine();
				System.out.print("Assunto: ");
				str_scanner.nextLine();
				System.out.print("Mensagem: ");
				str_scanner.nextLine();

				System.out.println("Enviando email para o suporte");
				try {
					Thread.sleep(2000);
				} catch (Exception e) {

				}

				System.out.println("Email enviado com sucesso!");
			}

			else if (opcao == 5) {
				System.out.println("Encerrando sistema...");

				try {
					Thread.sleep(3000);
				} catch (Exception e) {

				}

				System.out.println("Obrigado por utilizar o chatbot da Adega Morte Certa!");
				break;
			}
		}
	}
}

