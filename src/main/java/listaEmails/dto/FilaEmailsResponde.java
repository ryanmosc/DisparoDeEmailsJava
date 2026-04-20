package listaEmails.dto;

import listaEmails.model.StatusFilaEmailEnum;

import java.time.LocalDateTime;

public record FilaEmailsResponde(
        String emailDestinatario,
        String assunto,
        String mensagem,
        LocalDateTime dataEnvio,
        StatusFilaEmailEnum status,
        LocalDateTime dataCriacao
) {
}
