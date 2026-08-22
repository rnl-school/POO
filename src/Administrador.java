public class Administrador extends Usuario {

    public void acessarSistema()
    {
        IO.println(String.format("nome -" + Nome));
        IO.println(String.format("nome -" + Senha));
        IO.println(String.format("Acessando Sistema como administrador"));
    }


}
