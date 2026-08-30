public class UsuarioComum extends Usuario{
    @Override
    public void acessarSistema()
    {
        IO.println(String.format("Área do usuario comum."));
    }
}
