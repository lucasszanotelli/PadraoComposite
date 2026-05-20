/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package padraocomposite;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 2024122760121
 */


public class Departamento implements ItemLoja {

    private String nome;
    private List<ItemLoja> itens;

    public Departamento(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public void adicionar(ItemLoja item) {
        itens.add(item);
    }

    public void remover(ItemLoja item) {
        itens.remove(item);
    }

    @Override
    public void exibir(String espaco) {

        System.out.println(espaco + "+ Departamento: " + nome);

        for (ItemLoja item : itens) {
            item.exibir(espaco + "   ");
        }
    }

    @Override
    public double getPreco() {

        double total = 0;

        for (ItemLoja item : itens) {
            total += item.getPreco();
        }

        return total;
    }
}
