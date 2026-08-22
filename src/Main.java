import NovoPacote.UsuarioNovo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    //Usuario usuario = new Usuario("Rafael");
    //Usuario test = new Usuario("Expedito");
    Administrador adm =  new Administrador();
    UsuarioComum comum = new UsuarioComum();

    UsuarioNovo novo = new UsuarioNovo();
    IO.println(String.format("senha -" + adm.GetSenha()));
    adm.AlterarSenha("Nova@12345");
    IO.println(String.format("senha -" + adm.GetSenha()));
    adm.acessarSistema();
    comum.acessarSistema();

}
