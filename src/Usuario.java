abstract class Usuario {
    public String Nome;
    public String Email;
    protected String Senha;

    public Usuario()
    {
        Nome = "Rafael";
        Email = "rnl@cesar.org.br";
        Senha = "12345678";

    }

    public String GetSenha()
    {
        return Senha;
    }

    public void AlterarSenha(String novaSenha)
    {
        Senha = novaSenha;
    }

    public abstract void acessarSistema();
}
