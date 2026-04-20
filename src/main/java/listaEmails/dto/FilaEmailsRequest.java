package listaEmails.dto;

import listaEmails.model.StatusFilaEmailEnum;

import java.time.LocalDateTime;

public record FilaEmailsRequest(

        String emailDestinatario,
        String assunto,
        String mensagem,
        LocalDateTime dataEnvio
) {
}
