package modelo;

import java.io.Serializable;

public abstract class Financiamento implements Serializable {
    private static final long serialVersionUID= 1L;
    //Atributos da classe Financiamento
    private double valorImovel;
    private int prazoFinanciamento;
    private double taxajurosAnual;

    //construtor
    public Financiamento(double valorImoveldesejado, int prazoFinanciamentoanual, double taxajurosAnual) {
        this.valorImovel = valorImoveldesejado;
        this.prazoFinanciamento = prazoFinanciamentoanual;
        this.taxajurosAnual = taxajurosAnual;
    }

    //adicionando os getters
    public double getValorImovel(){
        return valorImovel;
    }

    public int getPrazoFinanciamento(){
        return prazoFinanciamento;
    }

    public double getTaxajurosAnual(){
        return taxajurosAnual;
    }

    //metodo para mostrar na tela os dados do financiamento
    public void Mostrar_financiamento(){
        System.out.println("Valor do imóvel: R$"+getValorImovel());
        System.out.println("Prazo do Financiamento: "+ getPrazoFinanciamento()+" anos");
        System.out.println("Taxa de juros anual: " + getTaxajurosAnual() + "%");
    }

    //metodo calculo pagamento mensal
    public abstract double calcularPagamentoMensal();
        //return (this.valorImovel / (this.prazoFinanciamento * 12)) * (1 + (this.taxajurosAnual /100/ 12));


    //metodo calcular pagamento total
    public abstract double calcularTotalpagamento();
        //return calcularPagamentoMensal() * prazoFinanciamento * 12;



}
