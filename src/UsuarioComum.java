public class UsuarioComum extends Usuario{

    public void acessarSistema()
    {
        IO.println(String.format("nome -" + Nome));
        IO.println(String.format("Acessando Sistema como usuario comum"));
    }
}
