package luis.parqueadero.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String placa;

    private String modelo;
    private String marca;
    private String tipoVehiculo; // Carro, Moto

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private User cliente; // Relación con tu entidad de seguridad
}
