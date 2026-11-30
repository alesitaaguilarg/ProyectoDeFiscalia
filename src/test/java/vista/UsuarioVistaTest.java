package vista;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

/** Verificación de la capa Vista para el inicio de sesión (RF 02). */
class UsuarioVistaTest {

    private final UsuarioVista vista = new UsuarioVista();

    @Test
    @DisplayName("RF 02: la pantalla de inicio de sesión usa la plantilla login")
    void muestraLogin() {
        assertEquals("login", vista.mostrarLogin());
    }

    @Test
    @DisplayName("RF 02: un RFC con formato inválido muestra un mensaje de error")
    void rfcInvalido() {
        ExtendedModelMap model = new ExtendedModelMap();
        assertEquals("login", vista.procesarLogin("RFC-INVALIDO", "secreta", model));
        assertTrue(model.containsAttribute("error"));
    }

    @Test
    @DisplayName("RF 02: una contraseña vacía muestra un mensaje de error")
    void contrasenaVacia() {
        ExtendedModelMap model = new ExtendedModelMap();
        vista.procesarLogin("PEAA900101", " ", model);
        assertTrue(model.containsAttribute("error"));
    }
}
