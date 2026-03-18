package br.unipar.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class ReverseCommand implements CommandHandler {

    @Override
    public Response handle(Request request){
        if(request.getArgs().isEmpty() || request.getArgs().size() > 2) {
            return Response.badRequest("Uso: inverter <palavra>");
        }

    try {
        String palavra = request.getArgs().getFirst();

        if (palavra.matches(".*\\d.*")){
            throw new IllegalArgumentException("Entrada incorreta. Não pode conter números.");
        }

        String invertida = new StringBuilder(palavra).reverse().toString();

        return Response.ok("Palavra invertida: " + invertida);
    } catch (IllegalArgumentException e) {
        return Response.badRequest(e.getMessage());
    }

    }



}
