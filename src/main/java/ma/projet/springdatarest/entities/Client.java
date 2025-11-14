package ma.projet.springdatarest.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;

    public Client(String nom, String email, List<Compte> comptes) {
        this.nom = nom;
        this.email = email;
        this.comptes = comptes;
    }

    @OneToMany(mappedBy = "client")
    @ToString.Exclude
    private List<Compte> comptes;
}
