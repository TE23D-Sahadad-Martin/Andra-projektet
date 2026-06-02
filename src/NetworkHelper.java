
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class NetworkHelper {

    private String serverUrl;

    public NetworkHelper(String serverUrl) {
        this.serverUrl = serverUrl;
    }

    public String fetchData(String endpoint) {
        StringBuilder result = new StringBuilder();

        try {
            URL url = new URL(serverUrl + endpoint);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }

            reader.close();
            connection.disconnect();

        } catch (Exception e) {
            System.out.println("Fel vid anslutning till servern: " + e.getMessage());
        }

        return result.toString();
    }
}