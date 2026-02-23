package hubspot.properties;

import com.google.api.client.util.Key;

import hubspot.properties.CreateContactProperties;
public class  CreateContactProperties {

    @Key
    public String email;

    @Key
    public String firstname;

    @Key
    public String lastname;

    public CreateContactProperties(){}

    public CreateContactProperties(String email, String firstname, String lastname){
        this.email = email;
        this.firstname = firstname;
        this.lastname = lastname;
    }
}