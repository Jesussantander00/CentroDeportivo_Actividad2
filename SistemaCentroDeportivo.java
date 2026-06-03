import java.util.Scanner;

public class SistemaCentroDeportivo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Lista listaGeneral = new Lista();
        Cola colaPendientes = new Cola();
        Pila historialProcesados = new Pila();

        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE RESERVAS DE CANCHAS ---");
            System.out.println("1. Registrar elemento (Reserva)");
            System.out.println("2. Ver todos los elementos registrados");
            System.out.println("3. Ver elementos pendientes");
            System.out.println("4. Procesar siguiente elemento");
            System.out.println("5. Ver historial de elementos procesados");
            System.out.println("6. Buscar elemento por código");
            System.out.println("7. Cancelar elemento pendiente");
            System.out.println("8. Deshacer último procesamiento");
            System.out.println("9. Ver cantidad de elementos");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    // REGISTRO OBLIGATORIO
                    System.out.print("Código de reserva: ");
                    String cod = scanner.nextLine();
                    System.out.print("Nombre del cliente: ");
                    String cliente = scanner.nextLine();
                    System.out.print("Tipo de cancha: ");
                    String cancha = scanner.nextLine();
                    
                    ReservaCancha nuevaReserva = new ReservaCancha(cod, cliente, cancha, "Pendiente");
                    
                    // Regla: Guardar en lista general y en cola de pendientes
                    listaGeneral.agregar(nuevaReserva);
                    colaPendientes.encolar(nuevaReserva);
                    System.out.println("Reserva registrada exitosamente.");
                    break;

                case 2:
                    System.out.println("\n--- TODAS LAS RESERVAS ---");
                    listaGeneral.mostrarAdelante();
                    break;

                case 3:
                    System.out.println("\n--- RESERVAS PENDIENTES ---");
                    colaPendientes.mostrar();
                    break;

                case 4:
                    // PROCESAMIENTO OBLIGATORIO
                    if (!colaPendientes.esVacia()) {
                        ReservaCancha procesada = (ReservaCancha) colaPendientes.desencolar();
                        procesada.setEstado("Procesada");
                        historialProcesados.apilar(procesada);
                        System.out.println("Reserva procesada: " + procesada.getCodigoReserva());
                    } else {
                        System.out.println("No hay reservas pendientes.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- HISTORIAL DE RESERVAS PROCESADAS ---");
                    historialProcesados.mostrar();
                    break;

                case 6:
                    // BUSCAR ELEMENTO
                    System.out.print("Ingrese el código de la reserva a buscar: ");
                    String codBusqueda = scanner.nextLine();
                    ReservaCancha reservaBusqueda = new ReservaCancha(codBusqueda, "", "", "");
                    
                    if (listaGeneral.contiene(reservaBusqueda)) {
                        System.out.println("La reserva existe en el sistema.");
                    } else {
                        System.out.println("Reserva no encontrada.");
                    }
                    break;

                case 7:
                    // CANCELAR PENDIENTE (REGLA: USAR COLA AUXILIAR)
                    System.out.print("Ingrese código de reserva pendiente a cancelar: ");
                    String codCancelar = scanner.nextLine();
                    Cola colaAuxiliar = new Cola();
                    boolean encontrada = false;

                    while (!colaPendientes.esVacia()) {
                        ReservaCancha actual = (ReservaCancha) colaPendientes.desencolar();
                        if (actual.getCodigoReserva().equals(codCancelar)) {
                            actual.setEstado("Cancelada");
                            encontrada = true;
                            System.out.println("Reserva cancelada con éxito.");
                        } else {
                            colaAuxiliar.encolar(actual);
                        }
                    }

                    // Devolver elementos a la cola original
                    while (!colaAuxiliar.esVacia()) {
                        colaPendientes.encolar(colaAuxiliar.desencolar());
                    }

                    if (!encontrada) System.out.println("La reserva no estaba en la cola de pendientes.");
                    break;

                case 8:
                    // DESHACER PROCESAMIENTO OBLIGATORIO
                    if (!historialProcesados.esVacia()) {
                        ReservaCancha ultimo = (ReservaCancha) historialProcesados.desapilar();
                        ultimo.setEstado("Pendiente");
                        colaPendientes.encolar(ultimo);
                        System.out.println("Se deshizo el procesamiento de la reserva: " + ultimo.getCodigoReserva());
                    } else {
                        System.out.println("No hay historial para deshacer.");
                    }
                    break;

                case 9:
                    System.out.println("Total en sistema (Lista): " + listaGeneral.cuentaElementos());
                    System.out.println("Total pendientes (Cola): " + colaPendientes.tamanio());
                    System.out.println("Total procesadas (Pila): " + historialProcesados.tamanio());
                    break;
                    
                case 10:
                    System.out.println("Saliendo del sistema...");
                    break;
            }
        } while (opcion != 10);
    }
}