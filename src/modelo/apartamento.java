package modelo;

import java.io.Serializable;

public class apartamento extends Financiamento implements Serializable {
    private static final long serialVersionUID=1L;
    int vagas_estacionamento;
    int numero_andar;

    //cosntrutor
    public apartamento(double valorImoveldesejado, int prazoFinanciamentoanual, double taxajurosAnual,int vagas_estacionamento,int numero_andar){
        super(valorImoveldesejado, prazoFinanciamentoanual, taxajurosAnual);
        this.vagas_estacionamento=vagas_estacionamento;
        this.numero_andar=numero_andar;
    }

    public int getVagasEstacionamento() {
        return vagas_estacionamento;
    }

    public int getNumeroAndar() {
        return numero_andar;
    }

    //metodo calculo pagamento mensal
    public double calcularPagamentoMensal() {
        double taxa_mensal= getTaxajurosAnual()/100/12;
        int meses_de_financiamento = getPrazoFinanciamento()*12;
        return (getValorImovel() * taxa_mensal) / (1 - Math.pow(1 + taxa_mensal, -meses_de_financiamento));
    }

    @Override
    public double calcularTotalpagamento() {
        return calcularPagamentoMensal() * getPrazoFinanciamento() * 12;
    }

    @Override
    public void Mostrar_financiamento() {
        super.Mostrar_financiamento();
        System.out.println("Vagas no estacionamento:"+this.vagas_estacionamento);
        System.out.println("Número do andar:"+this.numero_andar);
    }

    public String toString(){
        return "Apartamento\n"+"R$"+getValorImovel()+"\n"+getPrazoFinanciamento()+"anos\n"+getTaxajurosAnual()+"%\n"+
                getVagasEstacionamento()+"vagas\n"+getNumeroAndar()+"andar\n" + "\n";
    }
}
