import br.unipar.framework.miniframework.Dispatcher;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;
import br.unipar.frameworks.commands.HelloCommand;
import br.unipar.frameworks.commands.ReverseCommand;
import br.unipar.frameworks.commands.SomaCommand;
import br.unipar.frameworks.commands.UpperCommand;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Dispatcher dispatcher = new Dispatcher();

        dispatcher.register("hello", new HelloCommand());
        dispatcher.register("soma", new SomaCommand());
        dispatcher.register("maiuscula", new UpperCommand());
        dispatcher.register("inverter", new ReverseCommand());

        Scanner scanner = new Scanner(System.in);

        System.out.println("App iniciado! Digite um comando:" +
                " (Ex: 'hello', 'soma', 'maiuscula' ou 'inverter') ou 'sair' para sair.");

        while (true) {
            System.out.println("> ");
            String input = scanner.nextLine();

            if ("sair".equalsIgnoreCase(input)) {
                System.out.println("Encerrando a aplicação. Até logo!");
                break;
            }

            Request request = Request.fromInput(input);
            Response response = dispatcher.dispatch(request);

            System.out.println(response);
        }

        scanner.close();

    }
}