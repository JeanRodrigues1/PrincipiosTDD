package exc3;

public class Funcionario {
    private String nome;
    private String email;
    private double salarioBase;
    private Cargo cargo;

    // Construtor vazio para facilitar a criação nos testes
    public Funcionario() {
    }

    // Getters e Setters para todos os atributos
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public double getSalarioBase() {
        return salarioBase;
    }
    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
    public Cargo getCargo() {
        return cargo;
    }
    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }
}