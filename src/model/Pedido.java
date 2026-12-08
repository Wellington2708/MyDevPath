package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int idPedido;
    private LocalDateTime dataPedido;
    private double valorTotalPedido;
    private Usuario usuario;
    private Funcionario funcionarioResponsavel;
    private Fornecedor fornecedorVendedor;
    private List<ItemPedido> itens;

    public Pedido() {
        this.dataPedido = LocalDateTime.now();
        this.itens = new ArrayList<>();
    }

    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }

    public LocalDateTime getDataPedido() { return dataPedido; }
    public void setDataPedido(LocalDateTime dataPedido) { this.dataPedido = dataPedido; }

    public double getValorTotalPedido() { return valorTotalPedido; }
    
    public void setValorTotalPedido(double valorTotalPedido) { 
        this.valorTotalPedido = valorTotalPedido; 
    }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Funcionario getFuncionarioResponsavel() { return funcionarioResponsavel; }
    public void setFuncionarioResponsavel(Funcionario funcionarioResponsavel) { this.funcionarioResponsavel = funcionarioResponsavel; }

    public Fornecedor getFornecedorVendedor() { return fornecedorVendedor; }
    public void setFornecedorVendedor(Fornecedor fornecedorVendedor) { this.fornecedorVendedor = fornecedorVendedor; }

    public List<ItemPedido> getItens() { return itens; }

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
        calcularValorTotal();
    }

    public double calcularValorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
        this.valorTotalPedido = total;
        return total;
    }
}