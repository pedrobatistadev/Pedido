package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Cliente;
import entities.ItemPedido;
import entities.Pedido;
import entities.Produto;
import entities.enums.StatusPedido;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		
		System.out.println("Enter cliente data: ");
		System.out.print("Nome: ");
		String nome = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.next();
		System.out.print("Data nascimento (DD/MM/YYYY): ");
		Date nascimento = sdf.parse(sc.next());
		
		Cliente cliente = new Cliente(nome,email,nascimento);
		
		System.out.println("Entre com os dados do pedido: ");
		System.out.print("Status: ");
		StatusPedido status = StatusPedido.valueOf(sc.next());
		System.out.print("Quantos items terá no pedido ? ");
		int quantPedido = sc.nextInt();
		
		Pedido pedido = new Pedido(new Date(),status,cliente);
		
		for (int i = 1; i <= quantPedido; i++) {
			System.out.println("Entrando com o #" + i + " dado do item: ");
			System.out.print("Nome do produto: ");
			sc.nextLine();
			String product = sc.nextLine();
			System.out.print("Preço do produto: ");
			Double preco = sc.nextDouble();
			
			Produto produto = new Produto(product,preco);
			
			System.out.print("Quantidade: ");
			Integer quantidade = sc.nextInt();
			
			ItemPedido item = new ItemPedido(quantidade,preco,produto);
			pedido.addItem(item);
			
			System.out.println("");
		}
		
		System.out.println("SUMÁRIO DE PEDIDOS: ");
		System.out.println(pedido);
		
		
		sc.close();

	}

}
