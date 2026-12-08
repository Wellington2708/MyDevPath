package model;

public class Produto {
    private int idProduto;
    private String nomeProduto;
    private String categoriaProduto;
    private String autorProduto;
    private Fornecedor fornecedor;

    public Produto() {
    }

    public Produto(int idProduto, String nomeProduto, String categoriaProduto, String autorProduto, Fornecedor fornecedor) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.categoriaProduto = categoriaProduto;
        this.autorProduto = autorProduto;
        this.fornecedor = fornecedor;
    }

    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }

    public String getNomeProduto() { return nomeProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }

    public String getCategoriaProduto() { return categoriaProduto; }
    public void setCategoriaProduto(String categoriaProduto) { this.categoriaProduto = categoriaProduto; }

    public String getAutorProduto() { return autorProduto; }
    public void setAutorProduto(String autorProduto) { this.autorProduto = autorProduto; }

    public Fornecedor getFornecedor() { return fornecedor; }
    public void setFornecedor(Fornecedor fornecedor) { this.fornecedor = fornecedor; }

    public String exibirDados() {
        String nomeForn = (fornecedor != null) ? fornecedor.getNomeFornecedor() : "Não informado";
        return "ID: " + idProduto + " | Produto: " + nomeProduto + " | Categoria: " + categoriaProduto 
             + " | Autor: " + autorProduto + " | Fornecedor: " + nomeForn;
    }
    
    
    
}