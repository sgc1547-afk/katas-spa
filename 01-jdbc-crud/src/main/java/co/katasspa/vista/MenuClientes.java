package co.katasspa.vista;

import co.katasspa.dao.ClienteDAO;
import co.katasspa.modelo.Cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Menu de consola para gestionar los clientes del spa.
 * Permite insertar, consultar, actualizar y eliminar (CRUD).
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class MenuClientes {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        new MenuClientes().iniciar();
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            try {
                switch (opcion) {
                    case 1 -> registrarCliente();
                    case 2 -> listarClientes();
                    case 3 -> buscarCliente();
                    case 4 -> actualizarCliente();
                    case 5 -> eliminarCliente();
                    case 0 -> System.out.println("Hasta pronto.");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("===== KATAS SPA - GESTION DE CLIENTES =====");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Listar clientes");
        System.out.println("3. Buscar cliente por id");
        System.out.println("4. Actualizar cliente");
        System.out.println("5. Eliminar cliente");
        System.out.println("0. Salir");
    }

    private void registrarCliente() throws SQLException {
        Cliente cliente = leerDatosCliente(new Cliente());
        String error = cliente.validar();
        if (error != null) {
            System.out.println("No se guardo: " + error);
            return;
        }
        int id = clienteDAO.insertar(cliente);
        System.out.println("Cliente registrado con id " + id);
    }

    private void listarClientes() throws SQLException {
        List<Cliente> clientes = clienteDAO.listar();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        System.out.printf("%-4s %-15s %-15s %-30s %-12s%n", "ID", "NOMBRE", "APELLIDO", "CORREO", "TELEFONO");
        clientes.forEach(System.out::println);
    }

    private void buscarCliente() throws SQLException {
        int id = leerEntero("Id del cliente: ");
        Optional<Cliente> cliente = clienteDAO.buscarPorId(id);
        System.out.println(cliente.map(Cliente::toString).orElse("No existe un cliente con ese id."));
    }

    private void actualizarCliente() throws SQLException {
        int id = leerEntero("Id del cliente a actualizar: ");
        Optional<Cliente> existente = clienteDAO.buscarPorId(id);
        if (existente.isEmpty()) {
            System.out.println("No existe un cliente con ese id.");
            return;
        }
        Cliente cliente = leerDatosCliente(existente.get());
        String error = cliente.validar();
        if (error != null) {
            System.out.println("No se actualizo: " + error);
            return;
        }
        clienteDAO.actualizar(cliente);
        System.out.println("Cliente actualizado correctamente.");
    }

    private void eliminarCliente() throws SQLException {
        int id = leerEntero("Id del cliente a eliminar: ");
        System.out.println(clienteDAO.eliminar(id)
                ? "Cliente eliminado."
                : "No existe un cliente con ese id.");
    }

    private Cliente leerDatosCliente(Cliente cliente) {
        cliente.setNombre(leerTexto("Nombre: "));
        cliente.setApellido(leerTexto("Apellido: "));
        cliente.setCorreo(leerTexto("Correo: "));
        cliente.setTelefono(leerTexto("Telefono: "));
        return cliente;
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return lector.hasNextLine() ? lector.nextLine().trim() : "";
    }

    private int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto.isEmpty() && !lector.hasNextLine()) {
                return 0;
            }
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero.");
            }
        }
    }
}
