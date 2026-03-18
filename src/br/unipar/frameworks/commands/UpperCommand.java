package br.unipar.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;


public class UpperCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {
        if(request.getArgs().isEmpty() || request.getArgs().size() > 2) {
            return Response.badRequest("Uso: maiuscula <palavra>");
        }

        try {
            String palavra = request.getArgs().getFirst();

            if (palavra.matches(".*\\d.*")){
                throw new IllegalArgumentException("Entrada incorreta. Não pode conter números.");
            } else if (palavra.equals(palavra.toUpperCase())){
                throw new IllegalArgumentException("Entrada incorreta. A palavra já está em maisculo.");
            }

            return Response.ok("Palavra em maiusculo: " + palavra.toUpperCase());
        } catch (IllegalArgumentException e){
            return Response.badRequest(e.getMessage());
        }

    }

}
