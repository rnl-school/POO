public class Administrador extends Usuario {

    @Override
    public void acessarSistema()
    {
        IO.println(String.format("Painel administrativo."));
    }
}
