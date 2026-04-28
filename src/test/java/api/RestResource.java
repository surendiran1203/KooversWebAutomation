package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import static api.SpecBuilder.getRequestSpec;
import static api.SpecBuilder.getResponseSpec;
import static io.restassured.RestAssured.given;

public class RestResource {
    public static String token = null, cookie = null;

    public static Response post(String path, Object login) {
        return given(getRequestSpec()).body(login).when().post(path).then().spec(getResponseSpec()).extract()
                .response();

    }

    public static Response get(String path, HashMap<String, String> headers, HashMap<String, String> queryParams) {
        return given(getRequestSpec()).queryParams(queryParams).headers(headers).when().get(path).then()
                .spec(getResponseSpec()).extract().response();
    }

    public static Response get(String path, Map<String, String> headers, String pathParam) {
        return given(getRequestSpec()).headers(headers).when().get(path + pathParam).then().spec(getResponseSpec())
                .extract().response();
    }

    public static Response get(String path, String pathParam) {
        return given(getRequestSpec()).when().get(path + pathParam).then().spec(getResponseSpec()).extract().response();
    }

    public static Response get(String path) {
        RestAssured.urlEncodingEnabled = false;
        return given(getRequestSpec()).when().get(path).then().extract().response();
    }

    public static Response get(String pathParam, HashMap<String, String> headers) {
        return given(getRequestSpec()).headers(headers).when().get(pathParam).then().spec(getResponseSpec()).extract()
                .response();
    }

    public static Response post(String path, Map<String, String> headers, Object data) {
        return given(getRequestSpec()).headers(headers).body(data).when().post(path).then().spec(getResponseSpec())
                .extract().response();
    }

    public static Response put(String path, Object data) {
        return given(getRequestSpec()).body(data).when().put(path).then().spec(getResponseSpec())
                .extract().response();
    }

    public String currentLocalTime() {
        LocalTime now = LocalTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        String formattedTime = now.format(formatter);

        return formattedTime;
    }

    public String dbDateFormatter(String dateValue) {

        String isoDate = dateValue;

        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate date = LocalDate.parse(isoDate, inputFormatter);
        String formattedDate = date.format(outputFormatter);

        System.out.println(formattedDate);
        return formattedDate;

    }

    public static Map<String, String> getCookieAndToken() {
        {
            Map<String, String> data = new HashMap<>();
           

            String loginId = "QXV0b21hdGlvblBhcnRzTG9naW4=";
            String password = "S29vdmVyc0BhdXRvMQ==";
            String code = "MTAwMDAwMDA=";
            String logintype = "RU1QTE9ZRUU=";

            Response response = RestAssured.given()
                    // .baseUri("http://192.168.1.136:5050/ktest-stage/")
                    .baseUri("http://192.168.1.136:8080/kstage/").param("loginId", loginId).param("password", password)
                    .param("companyBranchCode", code).param("loginType", logintype).when().post("onAuthentication")
                    .then().extract().response();

            data.put("Token", response.header("Authorization"));
            data.put("Cookie", "cookie" + response.header("Set-Cookie"));
            token = response.header("Authorization");
            cookie = response.header("Set-Cookie");

            return data;
        }

    }
}