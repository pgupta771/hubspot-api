package hubspot.client;
import com.google.api.client.http.*;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.http.json.JsonHttpContent;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.json.gson.GsonFactory;
import com.google.gson.Gson;
import hubspot.config.HubspotConfig;
import hubspot.model.ContactRequest;
import hubspot.properties.CreateContactProperties;

import java.util.logging.Logger;


public class HubspotClient {



     //logger used to orint structered logs instead of system.out
     private static final Logger logger = Logger.getLogger(HubspotClient.class.getName());

     //httprequestfacory creates http requests , we create at a time and reuse
     private  final HttpRequestFactory requestFactory;

      public HubspotClient(){
       this.requestFactory = createRequestFactory();
     }
    private HttpRequestFactory createRequestFactory() {

        HttpTransport transport = new NetHttpTransport();
        JsonFactory jsonFactory = GsonFactory.getDefaultInstance();

        return transport.createRequestFactory(request -> {


            request.setParser(new JsonObjectParser(jsonFactory));

            // auth header
            request.getHeaders()
                    .setAuthorization("Bearer " + HubspotConfig.ACCESS_TOKEN);

            //  content type

        });
    }




                                          //Get contacts
    public String getContacts() throws Exception{

         // generic url represents url in structured format instead of raw string
        GenericUrl url= new GenericUrl(HubspotConfig.BASE_URL + HubspotConfig.CONTACTS_PATH);

        //log before making api call
    logger.info("Calling GET contacts ->" + url);

    //get request using request factory, request is prepared but not executed
        HttpRequest request = requestFactory.buildGetRequest(url);
        HttpResponse response = request.execute(); // exceute() -> actual network call to hubsppt

        String body = response.parseAsString();

        //log response status code
        logger.info("GET status->" + response.getStatusCode());
        return body;
    }
                                 // create contact

    public String createContact(String email, String first, String last) throws Exception{

     CreateContactProperties props = new CreateContactProperties(email,first,last);
        //wrapped properties inside request Pojo
        ContactRequest body = new ContactRequest(props);
        logger.info("BODY ->"+new Gson().toJson(body));


        // endpoint url
        GenericUrl url = new GenericUrl(HubspotConfig.BASE_URL + HubspotConfig.CONTACTS_PATH);
        logger.info("Calling POST create contact->" + url);

        //converted pojo -> json automatically using Gson faactory

        //converted pojo to json string using gson
        String jsonBodyString = new Gson().toJson(body);

        //logged it so I know what is exaclty being sent
        logger.info("BODY ->"+jsonBodyString);

        //jsonhttpcontent ensures correct content-type

        //used bytearraycontent instead of jsonhttpcontent
        HttpContent content = com.google.api.client.http.ByteArrayContent.fromString("application/json",jsonBodyString);

        // built POST request
        HttpRequest request = requestFactory.buildPostRequest(url,content);

        //executed network call
        HttpResponse response = request.execute();

        //parsing api response body to string


        logger.info("POST status->" + response.getStatusCode());
        return response.parseAsString();
    }
}
