package main;

import modelo.*;
import util.InterfaceUsuario;

import java.io.*;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Financiamento> financiamentos = new ArrayList<>();
        InterfaceUsuario interfaceUsuario = new InterfaceUsuario();
        DecimalFormat formatoDecimal = new DecimalFormat("#,##0.00");

        try {
            // Entrada de dados para CASA
            System.out.println("=== Cadastro de Financiamento para CASA ===");
            double valorCasa = interfaceUsuario.pedirValorImovel();
            int prazoCasa = interfaceUsuario.pedirPrazofinanciamento();
            double taxaJurosCasa = interfaceUsuario.pedirTaxaJuros();
            double areaCasa = interfaceUsuario.pedir_area();
            double terrenoCasa = interfaceUsuario.pedir_tam_terreno();

            //escrevendo as casas
            try {
                FileWriter escritor = new FileWriter("Financiamentos.txt");
                casa casa = new casa(valorCasa, prazoCasa, taxaJurosCasa, areaCasa, terrenoCasa);
                financiamentos.add(casa);
                escritor.append(casa.toString());

                casa outraCasa = new casa(100000, 10, 2, 1880, 5000);
                financiamentos.add(outraCasa);
                escritor.append(outraCasa.toString());

                escritor.flush();
                escritor.close();
            } catch (FileNotFoundException e){
                System.out.println("Arquivo não encontrado");
            } catch (Exception e) {
                System.out.println("Um erro inesperado aconteceu");
            }
            // Entrada de dados para APARTAMENTO
            System.out.println("=== Cadastro de Financiamento para APARTAMENTO ===");
            double valorApartamento = interfaceUsuario.pedirValorImovel();
            int prazoApartamento = interfaceUsuario.pedirPrazofinanciamento();
            double taxaJurosApartamento = interfaceUsuario.pedirTaxaJuros();
            int vagasEstacionamento = interfaceUsuario.pedir_vaga_estacionamento();
            int numeroDoAndar = interfaceUsuario.pedir_numero_andar();

            //escrevendo os apartamentos e terrenos
            try {
                FileWriter escritor2 = new FileWriter("Financiamentos.txt",true);
                apartamento apartamento1 = new apartamento(valorApartamento, prazoApartamento, taxaJurosApartamento, vagasEstacionamento, numeroDoAndar);
                financiamentos.add(apartamento1);
                escritor2.append(apartamento1.toString());

                apartamento apartamento2 = new apartamento(500000, 10, 10, 2, 7);
                financiamentos.add(apartamento2);
                escritor2.append(apartamento2.toString());

                terreno terreno1 = new terreno(500000, 10, 10, "Comercial");
                financiamentos.add(terreno1);
                escritor2.append(terreno1.toString());

                escritor2.flush();
                escritor2.close();

            }catch (FileNotFoundException e){
                System.out.println("Arquivo não encontrado");
            } catch (Exception e) {
                System.out.println("Um erro inesperado aconteceu");
            }
            // Impressão dos dados e valores
            double valordetodosimoveis = 0;
            double valordetodoFinanciamento = 0;

            for (int i = 0; i < financiamentos.size(); i++) {
                Financiamento financiamento = financiamentos.get(i);
                System.out.println("DADOS DO FINANCIAMENTO " + (i + 1));
                System.out.println(financiamento.getClass().getSimpleName() + ":");
                financiamento.Mostrar_financiamento();

                // Chama calcularPagamentoMensal() apenas uma vez e armazena o valor
                double pagamentoMensal = financiamento.calcularPagamentoMensal();
                System.out.println("O valor mensal de cada parcela será: R$" + formatoDecimal.format(pagamentoMensal));
                System.out.println("O total a ser pago pelo financiamento é : R$ " + formatoDecimal.format(financiamento.calcularTotalpagamento()));

                valordetodosimoveis += financiamento.getValorImovel();
                valordetodoFinanciamento += financiamento.calcularTotalpagamento();

                System.out.println();
            }

            System.out.println("SOMA TOTAL:");
            System.out.println("Imóveis: R$" + formatoDecimal.format(valordetodosimoveis));
            System.out.println("Financiamentos: R$" + formatoDecimal.format(valordetodoFinanciamento));

            //Lendo os dados salvos do arquivo
            System.out.println("\nDADOS SALVOS NO ARQUIVO 'Financiamento.txt'");
            try {
                BufferedReader leitor= new BufferedReader(new FileReader("Financiamentos.txt")) ;
                String linha;
                while ((linha = leitor.readLine()) != null){
                    System.out.println(linha);
                }
                leitor.close();
            }catch (FileNotFoundException e){
                System.out.println("Arquivo não encontrado");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            //Salvando o arrayList
            try {
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("Financiamentos2.txt"));
                out.writeObject(financiamentos);
                System.out.println("\nArrayList serializado com sucesso em 'Financiamentos2.txt'");
                out.flush();
                out.close();
            }catch (FileNotFoundException e){
                System.out.println("Arquivo não encontrado, na parte do salvamento");
            } catch (Exception e) {
                System.out.println("Erro inesperado, na parte do salvamento");
            }

            //mostrando o arraylist
            System.out.println("\nMOSTRANDO O ARRAYLIST SALVO 'Financiamentos2.txt'");
            try{
                ObjectInputStream in =new ObjectInputStream(new FileInputStream("Financiamentos2.txt"));
                ArrayList<Financiamento> listados= (ArrayList<Financiamento>) in.readObject();
                for (int i =0; i<listados.size();i++){
                    Financiamento f = listados.get(i);
                    System.out.println("Financiamento " + (i + 1) + ":");
                    f.Mostrar_financiamento();
                    System.out.println();
                }
                in.close();
            }catch (FileNotFoundException e){
                System.out.println("Arquivo não encontrado, na parte da leitura");
            } catch (Exception e) {
                System.out.println("Erro inesperado, na parte da leitura");
            }
        }catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }
}
