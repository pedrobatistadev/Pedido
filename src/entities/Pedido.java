package entities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import entities.enums.StatusPedido;

public class Pedido {
	
	private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	private static SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
	
	private Date momento;
	private StatusPedido status;
	
	Cliente cliente = new Cliente();
	List<ItemPedido> itens = new ArrayList<>();
	
	public Pedido() {
	}

	public Pedido(Date momento, StatusPedido status, Cliente cliente) {
		this.momento = momento;
		this.status = status;
		this.cliente = cliente;
	}

	public Date getMomento() {
		return momento;
	}

	public void setMomento(Date momento) {
		this.momento = momento;
	}

	public StatusPedido getStatus() {
		return status;
	}

	public void setStatus(StatusPedido status) {
		this.status = status;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public List<ItemPedido> getItens() {
		return itens;
	}
	
	public void addItem(ItemPedido item) {
		itens.add(item);
	}
	
	public void removeItem(ItemPedido item) {
		itens.remove(item);
	}
	
	public Double total() {
		double soma = 0.0;
		for (ItemPedido it: itens) {
			soma += it.subTotal();
		}
		return soma;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Momento do pedido: " + sdf.format(new Date()) + "\n");
		sb.append("Status do pedido: " + status + "\n");
		sb.append("Cliente: " + cliente.getNome() + " " + "(" + sdf1.format(cliente.getDataNascimento())+ ")" + " - " + cliente.getEmail() + "\n");
		sb.append("Itens do Pedido: \n");
		for (ItemPedido it: itens) {
			sb.append(it + "\n");
		}
		sb.append("Total price: R$" + String.format("%.2f", total()));
		return sb.toString();
	}
	
}
