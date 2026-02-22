package hubspot.service;
import hubspot.client.HubspotClient;

public class HubspotService {

    private final HubspotClient client;

    public HubspotService(HubspotClient client){
        this.client = client;
        }
        // explicit operation to fetch contacts
        public String getContacts() throws Exception{
        return client.getContacts();
    }

    public String createContact() throws Exception{
      String email = "test"+System.currentTimeMillis() + "@gmail.com";
      String first = "priyanshu";
      String last = "porwal";

      return client.createContact(email,first,last);
    }
}
