package logging;

public interface Formatter {

    String format(String name, LogLevel level, String message);

    default public String formatMessage( String message, Object ... args){
        StringBuilder resultMessage = new StringBuilder();
        int argsCounter = 0;

        for (int i = 0; i < message.length(); i++){
            char c = message.charAt(i);

            if (c == '%' && i + 1 < message.length() && message.charAt(i + 1) == '%') {
                resultMessage.append('%');
                i++;
                continue;
            }

            if (c == '%' && argsCounter < args.length){
                String replacement = String.valueOf(args[argsCounter]);
                resultMessage.append(replacement);
                argsCounter++;
                continue;

            }
            resultMessage.append(c);
        }
        return resultMessage.toString();
    }
}
