package listaEmails.controller;

import listaEmails.dto.FilaEmailsRequest;
import listaEmails.dto.FilaEmailsResponde;
import listaEmails.service.FilaEmailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/filaEmails")
public class FilaEmailController {
    private final FilaEmailsService service;

    @PostMapping
    public ResponseEntity<FilaEmailsResponde> criarEmail(@RequestBody FilaEmailsRequest request){
        FilaEmailsResponde emailsResponde = service.criarEmail(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(emailsResponde);
    }

    @GetMapping
    public ResponseEntity<List<FilaEmailsResponde>> vizualizarFilaEmails(){
        List<FilaEmailsResponde> fila = service.vizualizarFilaEmails();
        return ResponseEntity.ok(fila);
    }

}
