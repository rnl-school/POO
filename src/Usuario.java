class Usuario {
    public String Nome;
    public String Email;
    private String Senha;

    public Usuario(String nome, String email, String senha)
    {
        this.Nome = nome;
        this.Email = email;
        this.Senha = senha;

    }

    public void AlterarSenha(String senha)
    {
        this.Senha = senha;
    }

    public void Login()
    {
        IO.println(String.format("Fazendo login no sistema."));
    }

    public void Logout()
    {
        IO.println(String.format("Fazendo logout no sistema."));
    }

}
