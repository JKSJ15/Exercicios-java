public class Usuario {
    private String nome;
    private String email;
    private int idade;

    public Usuario(String nome, String email, int idade) {
        setNome(nome);
        setEmail(email);
        setIdade(idade);
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) throws IllegalArgumentException{
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido!");
        }
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) throws IllegalArgumentException{
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw  new IllegalArgumentException("Email inválido!");
        }
        this.email = email;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) throws IllegalArgumentException{
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa!");
        }
        this.idade = idade;
    }

    public void imprimir() {
        System.out.println("Usuário: " + this.nome + "/ idade: " + this.idade + "/ E-mail: " + this.email);
    }
}
