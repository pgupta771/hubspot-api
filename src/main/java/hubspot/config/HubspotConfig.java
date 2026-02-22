package hubspot.config;

public class HubspotConfig {
    // base url of hubspot api -> common for all the endpoints
    public static final String BASE_URL = "https://api.hubapi.com";
    //access token generated from hubspot private app that is used for authentication
    public static final String ACCESS_TOKEN = System.getenv("pat-na2-e4606d2d-2fe8-4973-940c-de2e2b00cf94");
    //endpoint path for contact api
    public static final String CONTACTS_PATH = "/crm/v3/objects/contacts";
}
