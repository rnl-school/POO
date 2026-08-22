abstract class Usuario {
    public String Nome;
    public String Email;
    private String Senha;

    public Usuario()
    {
        Nome = "Rafael";
        Email = "rnl@cesar.org.br";
        Senha = "12345678";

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

    public abstract void AcessarSistema();
}
