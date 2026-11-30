package controlador;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Verificación de RF 01 (usuarios) y RF 02 / RNF 03 (acceso por rol). */
class UsuarioControladorTest {

    private final UsuarioControlador controlador = new UsuarioControlador();

    @Test
    @DisplayName("RF 01: el código de empleado solo acepta dígitos")
    void codigoEmpleadoNumerico() {
        assertTrue(controlador.validarCodigoEmpleado("102345"));
        assertFalse(controlador.validarCodigoEmpleado("10A345"));
        assertFalse(controlador.validarCodigoEmpleado(""));
        assertFalse(controlador.validarCodigoEmpleado(null));
    }

    @Test
    @DisplayName("RF 01: el RFC sin homoclave es alfanumérico de 9 o 10 caracteres")
    void rfcSinHomoclave() {
        assertTrue(controlador.validarRFC("GOMA900101"));
        assertFalse(controlador.validarRFC("GOMA900101AB3"));
        assertFalse(controlador.validarRFC("GOMA-90010"));
        assertFalse(controlador.validarRFC(null));
    }

    @Test
    @DisplayName("RF 01: el registro exige todos los campos obligatorios")
    void datosRegistroCompletos() {
        assertTrue(controlador.validarDatosRegistro("Ana Pérez", "1023", "PEAA900101",
                "Analista", "Operativo", "Dirección de Administración", "apérez", "secreta"));
        assertFalse(controlador.validarDatosRegistro("Ana Pérez", "1023", "PEAA900101",
                "", "Operativo", "Dirección de Administración", "apérez", "secreta"));
    }

    @Test
    @DisplayName("RF 02: usuario y contraseña son obligatorios")
    void credencialesObligatorias() {
        assertTrue(controlador.validarCredenciales("PEAA900101", "secreta"));
        assertFalse(controlador.validarCredenciales("PEAA900101", " "));
        assertFalse(controlador.validarCredenciales("", "secreta"));
    }

    @Test
    @DisplayName("RF 02 / RNF 03: solo la Directora de Administración administra usuarios y consulta resultados")
    void accesoPorRol() {
        assertTrue(controlador.validarAdministrarUsuarios("Directora de Administración"));
        assertTrue(controlador.validarConsultaResultados("Directora de Administración"));
        assertFalse(controlador.validarAdministrarUsuarios("Jefe de área"));
        assertFalse(controlador.validarConsultaResultados("Servidor público"));
    }

    @Test
    @DisplayName("RF 01: modificar o eliminar requiere rol de Directora e id válido")
    void modificarEliminar() {
        assertTrue(controlador.validarModificarUsuario("Directora de Administración", "15"));
        assertFalse(controlador.validarEliminarUsuario("Directora de Administración", "0"));
        assertFalse(controlador.validarEliminarUsuario("Jefe de área", "15"));
    }
}
