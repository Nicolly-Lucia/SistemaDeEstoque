/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemadeestoque;

/**
 *
 * @author Admin
 */
import java.util.Scanner;

public class SistemaDeEstoque {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String[][] estoque = new String[3][4];
        
        // Cabeçalho
        String[] cabecalhos = {"Produto", "Quantidade", "Preço", "Valor Total"};
        
        System.out.println(" Sistema de Estoque\n");
        
        //Dados
        for (int i = 0; i < 3; i++) {
            System.out.println("Produto " + (i + 1) + ":");
            
            System.out.print("Nome: ");
            estoque[i][0] = scanner.nextLine();
            
            System.out.print("Quantidade: ");
            int quantidade = Integer.parseInt(scanner.nextLine());
            estoque[i][1] = String.valueOf(quantidade);
            
            System.out.print("Preço unitário: R$ ");
            double preco = Double.parseDouble(scanner.nextLine());
            estoque[i][2] = String.format("%.2f", preco);
            

            double valorTotal = quantidade * preco;
            estoque[i][3] = String.format("R$ %.2f", valorTotal);
            
            System.out.println();
        }
        
        scanner.close();
        
        System.out.println("Relatório do Estoque");
        
        System.out.printf("%-20s %-12s %-10s %-15s\n", 
         cabecalhos[0], cabecalhos[1], cabecalhos[2], cabecalhos[3]);
        System.out.println("------------------------------------------------------------------------");
        
        for (int i = 0; i < 3; i++) {
            System.out.printf("%-20s %-12s %-10s %-15s\n", 
                             estoque[i][0], estoque[i][1], estoque[i][2], estoque[i][3]);
        }
    }
}