package model;

public class Funcionario {
    private int idFuncionario;
    private String nomeFuncionario;
    private String cpfFuncionario;
    private String cargoFuncionario;
    private String emailFuncionario;

    public Funcionario() {
    }

    public Funcionario(int idFuncionario, String nomeFuncionario, String cpfFuncionario, String cargoFuncionario, String emailFuncionario) {
        this.idFuncionario = idFuncionario;
        this.nomeFuncionario = nomeFuncionario;
        this.cpfFuncionario = cpfFuncionario;
        this.cargoFuncionario = cargoFuncionario;
        this.emailFuncionario = emailFuncionario;
    }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public String getNomeFuncionario() { return nomeFuncionario; }
    public void setNomeFuncionario(String nomeFuncionario) { this.nomeFuncionario = nomeFuncionario; }

    public String getCpfFuncionario() { return cpfFuncionario; }
    public void setCpfFuncionario(String cpfFuncionario) { this.cpfFuncionario = cpfFuncionario; }

    public String getCargoFuncionario() { return cargoFuncionario; }
    public void setCargoFuncionario(String cargoFuncionario) { this.cargoFuncionario = cargoFuncionario; }

    public String getEmailFuncionario() { return emailFuncionario; }
    public void setEmailFuncionario(String emailFuncionario) { this.emailFuncionario = emailFuncionario; }

    public String exibirDados() {
        return "ID: " + idFuncionario + " | Funcionário: " + nomeFuncionario + " | Cargo: " + cargoFuncionario;
    }
}