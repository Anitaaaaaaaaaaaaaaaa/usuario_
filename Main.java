import controller.UsuarioController;
import view.UsuarioView;
import model.Usuario;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UsuarioController controller = new UsuarioController();
        UsuarioView view = new UsuarioView();

        List<Usuario> usuarios = controller.listarUsuarios();
        view.mostrarUsuarios(usuarios);
    }
}
