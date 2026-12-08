package model;

public class Fornecedor {
    private int idFornecedor;
    private String nomeFornecedor;
    private String cpfCnpjFornecedor;
    private String emailFornecedor;

    public Fornecedor() {
    }

    public Fornecedor(int idFornecedor, String nomeFornecedor, String cpfCnpjFornecedor, String emailFornecedor) {
        this.idFornecedor = idFornecedor;
        this.nomeFornecedor = nomeFornecedor;
        this.cpfCnpjFornecedor = cpfCnpjFornecedor;
        this.emailFornecedor = emailFornecedor;
    }

    public int getIdFornecedor() { return idFornecedor; }
    public void setIdFornecedor(int idFornecedor) { this.idFornecedor = idFornecedor; }

    public String getNomeFornecedor() { return nomeFornecedor; }
    public void setNomeFornecedor(String nomeFornecedor) { this.nomeFornecedor = nomeFornecedor; }

    public String getCpfCnpjFornecedor() { return cpfCnpjFornecedor; }
    public void setCpfCnpjFornecedor(String cpfCnpjFornecedor) { this.cpfCnpjFornecedor = cpfCnpjFornecedor; }

    public String getEmailFornecedor() { return emailFornecedor; }
    public void setEmailFornecedor(String emailFornecedor) { this.emailFornecedor = emailFornecedor; }

    public String exibirDados() {
        return "ID: " + idFornecedor + " | Fornecedor: " + nomeFornecedor + " | CPF/CNPJ: " + cpfCnpjFornecedor + " | E-mail: " + emailFornecedor;
    }
}