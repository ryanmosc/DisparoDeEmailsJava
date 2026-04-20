package listaEmails.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "filaEmails")
public class FilaEmails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emailDestinatario")
    private String emailDestinatario;

    @Column(name = "assunto")
    private String assunto;

    @Column(name = "mensagem")
    private String mensagem;

    @Column(name = "dataEnvio")
    private LocalDateTime dataEnvio;

    @Column(name = "status")
    private StatusFilaEmailEnum status;

    @Column(name = "dataCriacao")
    private LocalDateTime dataCriacao;
}
