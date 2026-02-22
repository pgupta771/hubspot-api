package hubspot;
import hubspot.client.HubspotClient;
import hubspot.service.HubspotService;



public class Main{
    public static void main(String[] args) throws Exception {
         // created client
        HubspotClient client = new HubspotClient();

        //injected client into service layer
        HubspotService service = new HubspotService(client);

        System.out.println(service.getContacts());
        System.out.println(service.createContact());

    }
}

