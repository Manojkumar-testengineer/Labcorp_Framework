package org.example.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.models.api.OrderRequest;

public class APIUtils {
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private Response lastResponse;
    

    public Response sendGetRequest(String endpoint) {
        lastResponse = RestAssured.given()
                .log().all()
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
        return lastResponse;
    }

    public Response sendPostRequest(String endpoint, String payload) {
        lastResponse = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(payload)
                .log().all()
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
        return lastResponse;
    }

    public Response sendPostRequest(String endpoint, OrderRequest orderRequest) {
        try {
            String payload = objectMapper.writeValueAsString(orderRequest);
            return sendPostRequest(endpoint, payload);
        } catch (Exception e) {
            throw new RuntimeException("Error converting OrderRequest to JSON", e);
        }
    }

    public Response getLastResponse() {
        return lastResponse;
    }

    public boolean validateStatusCode(int expectedStatusCode) {
        return lastResponse.getStatusCode() == expectedStatusCode;
    }

    public boolean responseContainsField(String fieldPath) {
        try {
            lastResponse.jsonPath().get(fieldPath);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Object getResponseField(String fieldPath) {
        try {
            return lastResponse.jsonPath().get(fieldPath);
        } catch (Exception e) {
            return null;
        }
    }

    public boolean validateFieldValue(String fieldPath, Object expectedValue) {
        try {
            Object actualValue = lastResponse.jsonPath().get(fieldPath);
            return actualValue != null && actualValue.equals(expectedValue);
        } catch (Exception e) {
            return false;
        }
    }

    public String getResponseHeader(String headerName) {
        return lastResponse.getHeader(headerName);
    }

    public boolean validateHeaders() {
        try {
            String contentType = lastResponse.getHeader("Content-Type");
            String contentLength = lastResponse.getHeader("Content-Length");
            return contentType != null && !contentType.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public String getResponseBody() {
        return lastResponse.getBody().asString();
    }
}

