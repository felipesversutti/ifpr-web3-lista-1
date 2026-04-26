package ifpr.web3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class ExerciciosController {

    // 1. Olá mundo
    @GetMapping("/")
    public String olaMundo() {
        return "Olá mundo";
    }

    // 2.a Informações da Requisição
    @GetMapping("/requisicao")
    public String getRequisicao(HttpServletRequest request) {
        return "Método: " + request.getMethod() + "<br>" +
               "URI do Pedido: " + request.getRequestURI() + "<br>" +
               "Protocolo: " + request.getProtocol();
    }

    // 2.b Cabeçalhos
    @GetMapping("/cabecalhos")
    public String getCabecalhos(
            @RequestHeader("host") String host,
            @RequestHeader("user-agent") String agent,
            @RequestHeader("accept-encoding") String encoding,
            @RequestHeader("accept-language") String language) {
        
        return "host: " + host + "<br>" +
               "user-agent: " + agent + "<br>" +
               "accept-encoding: " + encoding + "<br>" +
               "accept-language: " + language;
    }

    // 2.c Saudação
    @GetMapping("/saudacao")
    public String getSaudacao(@RequestParam(name = "nome") String nomeInformado) {
        return "Olá, " + nomeInformado + "!";
    }
}