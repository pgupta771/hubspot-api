package hubspot.model;
import com.google.api.client.util.Key;
import hubspot.properties.CreateContactProperties;


public class ContactRequest {

@Key("properties")
public CreateContactProperties properties;

    public ContactRequest(){}

    public ContactRequest(CreateContactProperties properties){

        this.properties = properties;
    }
}
