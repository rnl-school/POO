//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    //Usuario usuario = new Usuario("Rafael");
    //Usuario test = new Usuario("Expedito");
    Administrador administrador =  new Administrador();
    UsuarioComum usuarioComum = new UsuarioComum();

    administrador.Login(); // fazendo login no sistema
    administrador.AcessarSistema(); // acessando o sistema como administrador
    administrador.Logout(); // fazendo logout no sistema

    usuarioComum.Login(); // fazendo login no sistema
    usuarioComum.AcessarSistema();// acessando o sistema como usuario comum
    usuarioComum.Logout(); // fazendo logout no sistema

}
