package academy.wakanda.wakacop.pauta.application.api;


import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/pauta")
public interface PautaAPI {
    PautaCadastradaResponse cadastraPauta(NovaPautaRequest novaPautaRequest);
}
