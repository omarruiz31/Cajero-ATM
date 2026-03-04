import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Movimiento {

    public enum Tipo { DEPOSITO, RETIRO, PAGO, CREACION }

    private final String id;
    private final Tipo tipo;
    private final double monto;
    private final LocalDateTime fecha;
    private  String servicio;

    public Movimiento(Tipo tipo, double monto) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = LocalDateTime.now();
    }

    public Movimiento(Tipo tipo, double monto, String servicio){
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = LocalDateTime.now();
        this.servicio = servicio;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String servicioStr = (servicio != null) ? " | " + servicio : "";
        return String.format("[%s] %s | %-8s | $%.2f%s",
                id, fecha.format(fmt), tipo, monto, servicioStr);
    }

    public String getId(){
        return id;
    }
    public Tipo getTipo(){
        return tipo;
    }
    public double getMonto(){
        return monto;
    }
    public LocalDateTime getFecha(){
        return fecha;
    }
}