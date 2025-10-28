package modelo;

import java.io.Serializable;

public class casa extends Financiamento implements Serializable {
    private static final long serialVersionUID=1L;

    // Atributos
    private double area_construida;
    private double tamanho_terreno;
    private static final double valor_acrescimo_padrao = 80;
    private boolean mensagemExibida = false;

    // Construtor
    public casa(double valorImoveldesejado, int prazoFinanciamentoanual, double taxajurosAnual,
                double area_construida, double tamanho_terreno) {
        super(valorImoveldesejado, prazoFinanciamentoanual, taxajurosAnual);
        this.area_construida = area_construida;
        this.tamanho_terreno = tamanho_terreno;
    }

    public double getAreaConstruida() {
        return area_construida;
    }

    public double getTamanhoTerreno() {
        return tamanho_terreno;
    }

    private double calcularJurosMensal() {
        return (this.getTaxajurosAnual() / 100) / 12;
    }

    public void validar_mensalidade() throws AumentoMaiorDoQueJurosException {
        double juros_mensal_valor = calcularJurosMensal() * this.getValorImovel();
        if (valor_acrescimo_padrao > (juros_mensal_valor / 2)) {
            throw new AumentoMaiorDoQueJurosException(
                    "O acréscimo de R$ " + valor_acrescimo_padrao + " é maior que a metade dos juros mensais (R$ " + (juros_mensal_valor / 2) + ")."
            );
        }
    }

    public double calcularPagamentoMensal() {
        double juros_mensal_decimal = calcularJurosMensal();
        double valor_acrescimo = valor_acrescimo_padrao;

        try {
            validar_mensalidade();
        } catch (AumentoMaiorDoQueJurosException e) {
            if (!mensagemExibida) {
                System.out.println("ATENÇÃO: " + e.getMessage());
                mensagemExibida = true;
            }
            valor_acrescimo = (juros_mensal_decimal * this.getValorImovel()) / 2;
        }

        double base_mensal = this.getValorImovel() / (this.getPrazoFinanciamento() * 12);
        double juros_mensal_valor = this.getValorImovel() * juros_mensal_decimal;
        return base_mensal + juros_mensal_valor + valor_acrescimo;
    }

    @Override
    public double calcularTotalpagamento() {
        return calcularPagamentoMensal() * this.getPrazoFinanciamento() * 12;
    }

    @Override
    public void Mostrar_financiamento() {
        super.Mostrar_financiamento();
        System.out.println("Área construída: " + this.area_construida + " m²");
        System.out.println("Tamanho do terreno: " + this.tamanho_terreno + " m²");
    }

    public String toString(){
        return "CASA\n"+"R$"+getValorImovel()+"\n"+getPrazoFinanciamento()+"anos\n"+getTaxajurosAnual()+"%\n"+
                getAreaConstruida()+"m²\n"+getTamanhoTerreno()+"m²\n" + "\n";
    }
}
