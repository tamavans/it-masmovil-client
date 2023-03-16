package es.gossan.it.masmovil.client;

import es.gossan.it.rest.client.ApiClient;
import es.gossan.it.rest.client.auth.ApiKeyAuth;

public class Configuration {
    private static ApiClient defaultApiClient = new ApiClient();

    private Configuration() {

    }

    /**
     * Get the default API client, which would be used when creating API instances without providing an API client.
     *
     * @return Default API client
     */
    public static ApiClient getDefaultApiClient() {
        defaultApiClient.getAuthentications().clear();
        defaultApiClient.getAuthentications().put("bearer", new ApiKeyAuth("header", "Authorization"));
        defaultApiClient.getJsonMimes().add("application/octetstream"); // El API devuelve este mime asociado a un JSON.
        return defaultApiClient;
    }

    /**
     * Set the default API client, which would be used when creating API instances without providing an API client.
     *
     * @param apiClient
     *            API client
     */
    public static void setDefaultApiClient(ApiClient apiClient) {
        defaultApiClient = apiClient;
    }
}
