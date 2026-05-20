/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padraocomposite;

/**
 *
 * @author 2024122760121
 */
public class Produto implements ItemLoja{

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public void exibir(String espaco) {
        System.out.println(espaco + "- Produto: " + nome + " | R$ " + preco);
    }

    @Override
    public double getPreco() {
        return preco;
    }
    
}
