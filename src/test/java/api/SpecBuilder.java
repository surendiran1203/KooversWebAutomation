package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import utilities.ConfigLoader;

import java.util.HashMap;
import java.util.Map;

public class SpecBuilder {

    public static RequestSpecification getRequestSpec()
    {
        ConfigLoader configLoader = new ConfigLoader();
        Map<String, String> result = new HashMap<>();
        HashMap<String, String> headers = new HashMap<>();
        if (RestResource.token == null && RestResource.cookie == null) {
            Map<String, String> data = RestResource.getCookieAndToken();
            headers.put("authorization", data.get("Token"));
            headers.put("Cookies", data.get("Cookie").split(";")[0]);
            RestResource.token=data.get("Token");
            RestResource.cookie=data.get("Cookie").split(";")[0];
            System.out.println("***************Generating TOKEN*************"+data);
        }

        headers.put("Authorization", RestResource.token);
        headers.put("Cookies", RestResource.cookie);

        headers.put("user-agent", "DTzzsSBD+sWVWz6/GUXmD/w283Q68LqYgt4dANUCJIfDcK+7YkI5m5HbgWyWjUuc");
        headers.put("Host", "192.168.1.136:8080");
        headers.put("content-type", "application/json");
        headers.put("referer", "http://192.168.1.136");

        return new RequestSpecBuilder().setBaseUri(configLoader.getProperty("Baseurl")).addHeaders(headers)
                .setContentType(ContentType.JSON).log(LogDetail.ALL).build();
    }

    public static ResponseSpecification getResponseSpec() {
        return new ResponseSpecBuilder().log(LogDetail.ALL).build();
    }
}
