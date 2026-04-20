package listaEmails.repository;

import listaEmails.model.FilaEmails;
import listaEmails.model.StatusFilaEmailEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface FilaEmailsRepository extends JpaRepository <FilaEmails, Long> {
    List<FilaEmails> findByStatusAndDataEnvioLessThanEqualOrderByDataEnvioAsc(
            StatusFilaEmailEnum status,
            LocalDateTime data
    );
}
