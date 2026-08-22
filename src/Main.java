//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Administrador administrador =  new Administrador("Rafael", "rnl@gmail.com");
    UsuarioComum usuarioComum = new UsuarioComum();

    administrador.Login(); // fazendo login no sistema
    administrador.Logout(); // fazendo logout no sistema

    usuarioComum.Login(); // fazendo login no sistema
    usuarioComum.Logout(); // fazendo logout no sistema

}
