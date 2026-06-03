public class ReservaCancha {
    private String codigoReserva;
    private String nombreCliente;
    private String tipoCancha; // Ej: Fútbol, Tenis, Baloncesto
    private String estado;     // Ej: Pendiente, Procesada, Cancelada

    // Constructor
    public ReservaCancha(String codigoReserva, String nombreCliente, String tipoCancha, String estado) {
        this.codigoReserva = codigoReserva;
        this.nombreCliente = nombreCliente;
        this.tipoCancha = tipoCancha;
        this.estado = estado;
    }

    // Getters y Setters
    public String getCodigoReserva() { return codigoReserva; }
    public void setCodigoReserva(String codigoReserva) { this.codigoReserva = codigoReserva; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public String getTipoCancha() { return tipoCancha; }
    public void setTipoCancha(String tipoCancha) { this.tipoCancha = tipoCancha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    // toString
    @Override
    public String toString() {
        return "ReservaCancha{" +
                "codigo='" + codigoReserva + '\'' +
                ", cliente='" + nombreCliente + '\'' +
                ", cancha='" + tipoCancha + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }

    // equals obligatorio comparando por el identificador principal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ReservaCancha reserva = (ReservaCancha) obj;
        return codigoReserva.equals(reserva.codigoReserva);
    }
}