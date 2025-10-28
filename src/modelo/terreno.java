package modelo;

import java.io.Serializable;

public class terreno extends Financiamento implements Serializable {
    private static final long serialVersionUID=1L;
    String tipo_zona;
    public terreno(double valorImoveldesejado, int prazoFinanciamentoanual, double taxajurosAnual,String tipo_zona){
        super(valorImoveldesejado, prazoFinanciamentoanual, taxajurosAnual);
        this.tipo_zona=tipo_zona;
    }

    public String getTipoZona() {
        return tipo_zona;
    }

    //metodo calculo pagamento mensal
    public double calcularPagamentoMensal() {
        return (this.getValorImovel() / (this.getPrazoFinanciamento() * 12)) * (1 + (this.getTaxajurosAnual() /100/ 12)) * 1.02;
    }

    @Override
    public double calcularTotalpagamento() {
        return calcularPagamentoMensal() * getPrazoFinanciamento() * 12;
    }

    @Override
    public void Mostrar_financiamento() {
        super.Mostrar_financiamento();
        System.out.println("O tipo da zona do terreno é:"+this.tipo_zona);
    }

    public String toString(){
        return "TERRENO\n"+"R$"+getValorImovel()+"\n"+getPrazoFinanciamento()+"anos\n"+getTaxajurosAnual()+"%\n"+
                getTipoZona()+"\n";
    }
}
