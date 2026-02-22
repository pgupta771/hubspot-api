package hubspot.model;
import hubspot.properties.ContactProperties;

import java.util.Map;


public class ContactRequest {

public ContactProperties properties;

    public ContactRequest(ContactProperties properties){
        this.properties = properties;
    }
}
