package util;
import modelo.Financiamento;

import java.util.Scanner;

public class InterfaceUsuario {
    Scanner scanner = new Scanner(System.in);
    //metodo pedir valor do imovel
    public double pedirValorImovel() {
        double respvalorimovel = 0;
        boolean entradavalidada= false;
        do{
            try {
                System.out.println("Qual seria o valor do Imóvel ?");
                respvalorimovel = scanner.nextDouble();
                if (respvalorimovel<0){
                    System.out.println("O banco não aceita valores negativos, tente novamente");
                }else {
                    entradavalidada=true;
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida, tente novamente.");
            }finally {
                scanner.nextLine();
            }
        }while (!entradavalidada);
        return respvalorimovel;
    }

    //metodo para pedir prazo do financiamento
    public int pedirPrazofinanciamento() {
        int respPrazofinanciamento = 0;
        boolean entradavalidada= false;
        do{
            try {
                System.out.println("Qual seria o prazo, em anos, do financiamento ?");
                respPrazofinanciamento = scanner.nextInt();
                if (respPrazofinanciamento < 0) {
                    System.out.println("O banco não aceita um prazo de financiamento negativo,tente novamente.");
                } else if (respPrazofinanciamento > 50) {
                    System.out.println("O banco não aceita um prazo de finaciamento maior que 50 anos, tente novamente.");
                }else {
                    entradavalidada= true;
                }
            }catch(Exception e){
                System.out.println("Entrada inválida,tente novamente");
            }finally {
                scanner.nextLine();
            }
        }while (!entradavalidada);
        return respPrazofinanciamento;
    }

    //metodo para pedir ao usuario a taxa de juros
    public double pedirTaxaJuros() {
        double respTaxaJuros=0;
        boolean entradavalidada= false;
        do {
            try {
                System.out.println("Qual seria a taxa de juros anual ?");
                respTaxaJuros = scanner.nextDouble();
                if (respTaxaJuros < 0) {
                    System.out.println("O banco não aceita uma taxa de juros negativa, tente novamente.");
                } else if (respTaxaJuros > 1000) {
                    System.out.println("Essa taxa de juros está muito alta, tente outra menor.");
                }else {
                    entradavalidada=true;
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida,tente novamente");;
            }finally {
                scanner.nextLine();
            }
        }while (!entradavalidada);
        return respTaxaJuros;
    }

    // METODOS ESPECIFICOS PARA CASA
    public double pedir_area(){
        double area = 0;
        boolean entradavalidada= false;
        do {
            try {
                System.out.println("Qual o tamanho da area construida em m²: ");
                area = scanner.nextDouble();
                if (area <= 0) {
                    System.out.println("Área inválida. Por favor, informe um valor maior que zero.");
                }else {
                    entradavalidada=true;
                }
            }catch (Exception e){
                System.out.println("Entrada Inválida, tente novamente");
            }finally {
                scanner.nextLine();
            }
        }while(!entradavalidada);
        return area;
    }

    public double pedir_tam_terreno(){
        double terreno = 0;
        boolean entradavalidada= false;
        do {
            try {
                System.out.println("Qual o tamanho do terreno: ");
                terreno = scanner.nextDouble();
                if (terreno <= 0) {
                    System.out.println("Tamanho inválido. Por favor, informe um valor maior que zero.");
                }else{
                    entradavalidada=true;
                }
            } catch (Exception e) {
                System.out.println("Entrada Inválida, tente novamente");
            }finally {
                scanner.nextLine();
            }
        }while(!entradavalidada);
        return terreno;
    }

    //METODOS ESPECIFICOS PARA APARTAMENTO
    public int pedir_vaga_estacionamento(){
        int vagas=0;
        boolean entradavalidada= false;
        do{
            try {
                System.out.println("Qual a quantidade de vagas no estacionamento desse apartamento:");
                vagas = scanner.nextInt();
                if (vagas < 0) {
                    System.out.println("Número inválido. Informe um número igual ou maior que zero.");
                }else{
                    entradavalidada=true;
                }
            } catch (Exception e) {
                System.out.println("Entrada Inválida, tente novamente");
            }
        }while(!entradavalidada);
        return vagas;
    }

    public int pedir_numero_andar(){
        int andar=0;
        boolean entradavalidada= false;
        do{
            try {
                System.out.println("Qual o número do andar desse apartamento:");
                andar = scanner.nextInt();
                if (andar <= 0) {
                    System.out.println("Número inválido. Informe um número maior que zero.");
                }else{
                    entradavalidada=true;
                }
            } catch (Exception e) {
                System.out.println("Entrada Inválida, tente novamente");
            }finally{
                scanner.nextLine();
            }
        }while(!entradavalidada);
        return andar;
    }

    //METODOS ESPECIFICOS PARA TERRENO
    public String pedirTipoZona() {
        String tipo= "";
        boolean entradavalidada= false;
        do {
            try {
                System.out.println("Tipo de zona (residencial/comercial):");
                tipo = scanner.nextLine();
                if (!tipo.equals("residencial") && !tipo.equals("comercial")) {
                    System.out.println("Tipo inválido. Digite 'residencial' ou 'comercial'.");
                }else{
                    entradavalidada=true;
                }
            } catch (Exception e) {
                System.out.println("Entrada Inválida, tente novamente");
            }finally {
                scanner.nextLine();
            }
        } while (!entradavalidada);
        return tipo;
    }
}
