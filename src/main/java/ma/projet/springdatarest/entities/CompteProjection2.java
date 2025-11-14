package ma.projet.springdatarest.entities;
import org.springframework.data.rest.core.config.Projection;

public interface CompteProjection2 {
        double getSolde();
        TypeCompte getType();
}
