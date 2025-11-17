import org.json.JSONObject;

public class Conversor {

    public static double converter(double valor, String destino, JSONObject json) {

        JSONObject rates = json.getJSONObject("conversion_rates");
        double taxaDestino = rates.getDouble(destino);

        return valor * taxaDestino;
    }
}
