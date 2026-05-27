/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package padraocomposite;

/**
 *
 * @author 2024122760121
 */
public class PadraoComposite {

    public static void main(String[] args) {
        Produto cooler = new Produto("Cooler Gamer", 250);
        Produto memoria = new Produto("Memória RAM 16GB", 400);
        Produto mouse = new Produto("Mouse RGB", 150);
        Produto teclado = new Produto("Teclado Mecânico", 300);
        Produto ps5 = new Produto("Playstation 5", 4500);

        // Departamentos
        Departamento hardware = new Departamento("Hardware");
        Departamento perifericos = new Departamento("Periféricos");
        Departamento games = new Departamento("Games");
        Departamento componentes = new Departamento("Componentes");

        // Adicionando produtos
        componentes.adicionar(cooler);
        componentes.adicionar(memoria);

        hardware.adicionar(componentes);

        perifericos.adicionar(mouse);
        perifericos.adicionar(teclado);

        games.adicionar(ps5);

        // Loja principal
        Departamento loja = new Departamento("Loja Virtual");

        loja.adicionar(hardware);
        loja.adicionar(perifericos);
        loja.adicionar(games);

        // Exibição
        loja.exibir("");

        System.out.println("\nValor total da loja: R$ " + loja.getPreco());
    }

}
