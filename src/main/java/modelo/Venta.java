package modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Venta implements Serializable {

    private String codigoVenta;
    private String codigoUsuario;
    private String codigoObra;
    private String fechaVenta;
    private double precioVenta;
    private String metodoPago;
    private String estado;

    public Venta() {
        this.fechaVenta = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public Venta(String codigoVenta, String codigoUsuario, String codigoObra,
            double precioVenta, String metodoPago, String estado) {
        this.codigoVenta = codigoVenta;
        this.codigoUsuario = codigoUsuario;
        this.codigoObra = codigoObra;
        this.fechaVenta = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.precioVenta = precioVenta;
        this.metodoPago = metodoPago;
        this.estado = estado;
    }

    public String getCodigoVenta() {
        return codigoVenta;
    }

    public void setCodigoVenta(String codigoVenta) {
        this.codigoVenta = codigoVenta;
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(String codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public String getCodigoObra() {
        return codigoObra;
    }

    public void setCodigoObra(String codigoObra) {
        this.codigoObra = codigoObra;
    }

    public String getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(String fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return codigoVenta + "|" + codigoUsuario + "|" + codigoObra + "|"
                + fechaVenta + "|" + precioVenta + "|" + metodoPago + "|" + estado;
    }
}
