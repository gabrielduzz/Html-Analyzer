import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;

public class HtmlAnalyzer {
    public static final String MSG_MALFORMED = "malformed HTML";
    public static final String MSG_CONNECTION_ERROR = "URL connection error";

    public static void main(String[] args) {
        if (args.length != 1) {
            System.exit(64);
        }

        String siteUrl = args[0];

        try {
            String answer = fetchUrl(siteUrl);
            System.out.println(answer);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println(MSG_CONNECTION_ERROR);
            return;
        }
    }

    private static String fetchUrl(String siteUrl) throws IOException, IllegalArgumentException {
        URI uri = URI.create(siteUrl);
        URL url = uri.toURL();

        URLConnection connection = url.openConnection();

        return processUrl(connection);
    }

    private static String processUrl(URLConnection connection) throws IOException {
        Parser parser = new Parser();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
            String rawLine;

            while ((rawLine = br.readLine()) != null) {
                if (!parser.analyzeLine(rawLine)) {
                    return MSG_MALFORMED;
                }
            }

        }

        if (!parser.areAllTagsClosed()) {
            return MSG_MALFORMED;
        }

        return parser.getDeepestString();
    }

}