package listaEmails.service;

import listaEmails.Utils.EmailSender;
import listaEmails.model.StatusFilaEmailEnum;
import listaEmails.repository.FilaEmailsRepository;
import listaEmails.dto.FilaEmailsRequest;
import listaEmails.dto.FilaEmailsResponde;
import listaEmails.model.FilaEmails;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class FilaEmailsService {

    private final FilaEmailsRepository repository;
    private final EmailSender emailSender;


    public FilaEmailsResponde converter(FilaEmails resp) {
        return new FilaEmailsResponde(
                resp.getEmailDestinatario(),
                resp.getAssunto(),
                resp.getMensagem(),
                resp.getDataEnvio(),
                resp.getStatus(),
                resp.getDataCriacao()
        );
    }

    public FilaEmailsResponde criarEmail(FilaEmailsRequest request) {

        if (request.dataEnvio().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Data de envio não pode ser no passado");
        }

        FilaEmails salvo = new FilaEmails();
        salvo.setEmailDestinatario(request.emailDestinatario());
        salvo.setAssunto(request.assunto());
        salvo.setMensagem(request.mensagem());
        salvo.setDataEnvio(request.dataEnvio().withSecond(0).withNano(0));
        salvo.setStatus(StatusFilaEmailEnum.PENDENTE);
        salvo.setDataCriacao(LocalDateTime.now());
        repository.save(salvo);

        return converter(salvo);
    }

    public List<FilaEmailsResponde> vizualizarFilaEmails() {
        return repository.findAll().stream().map(this::converter).toList();
    }

    @Scheduled(fixedRate = 60000)
    public void enviarEmail() {
        System.out.println("Verificação em andamento: " + LocalDateTime.now());

        List<FilaEmails> lista = repository.findByStatusAndDataEnvioLessThanEqualOrderByDataEnvioAsc(StatusFilaEmailEnum.PENDENTE, LocalDateTime.now());


        for (FilaEmails e : lista) {

            if (e.getStatus() != StatusFilaEmailEnum.PENDENTE) continue;

            e.setStatus(StatusFilaEmailEnum.PROCESSANDO);
            repository.save(e);


            try {
                emailSender.enviarEmail(e.getEmailDestinatario(), e.getAssunto(), e.getMensagem());
                e.setStatus(StatusFilaEmailEnum.ENVIADO);
                repository.save(e);
            } catch (Exception ex) {
                e.setStatus(StatusFilaEmailEnum.FALHA);
                repository.save(e);
            }
        }
    }
}
