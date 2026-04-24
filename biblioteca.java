public abstract class UsuarioSistema {
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
 
    public UsuarioSistema(int id, String nome, String cpf, String telefone, String email) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
    }
 
    public void atualizarDados(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        System.out.println("Dados atualizados com sucesso.");
    }
 
    public boolean fazerLogin(String cpf, String senha) {
        // Simulação de login
        if (this.cpf.equals(cpf) && senha != null && !senha.isEmpty()) {
            System.out.println("Login realizado com sucesso para: " + this.nome);
            return true;
        }
        System.out.println("Falha no login.");
        return false;
    }
 
    public void consultarLivros(SistemaBiblioteca sistema, String termo) {
        sistema.buscarLivro(termo);
    }
 
    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }
 
    public void setNome(String nome) { this.nome = nome; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setEmail(String email) { this.email = email; }
 
    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | CPF: " + cpf + " | Email: " + email;
    }
