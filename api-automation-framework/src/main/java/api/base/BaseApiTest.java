package api.base;

import common.config.ConfigManager;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;


public class BaseApiTest {
    static ConfigManager config = ConfigManager.getInstance();

   
    @BeforeMethod
    public void setUpBaseURI() {

        RestAssured.baseURI = config.get("api.base.uri");

        if (config.getBoolean("api.ssl.relaxed", true)) {
            RestAssured.useRelaxedHTTPSValidation();
        }
    }

}
