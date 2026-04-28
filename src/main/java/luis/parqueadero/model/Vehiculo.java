package luis.parqueadero.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 6) // Validación de longitud
    private String placa;

    private String modelo;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User cliente;

    // --- ESTO ES LO NUEVO ---
    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoVehiculo tipoVehiculo;
}