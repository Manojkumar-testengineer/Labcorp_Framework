package org.example.stepdefs.api;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.Assert;
import org.example.config.FrameworkConfig;
import org.example.models.api.OrderRequest;
import org.example.utils.APIUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Step Definitions for Beeceptor API Testing
 */
public class BeeceptorAPIStepDefs {

    private APIUtils apiUtils;
    private Response response;
    private OrderRequest orderRequest;

    public BeeceptorAPIStepDefs() {
        apiUtils = new APIUtils();
    }

    // GET Request Steps
    @Given("User sends a GET request")
    public void userSendsAGetRequest() {
        response = apiUtils.sendGetRequest(FrameworkConfig.API_GET_ENDPOINT);
        Assert.assertNotNull("GET request response is null", response);
    }

    @Then("User validates that response contains {string} field")
    public void userValidatesResponseContainsField(String fieldPath) {
        boolean fieldExists = apiUtils.responseContainsField(fieldPath);
        Assert.assertTrue("Response does not contain field: " + fieldPath, fieldExists);
    }

    @And("User validates that all response headers are present")
    public void userValidatesResponseHeaders() {
        boolean headersValid = apiUtils.validateHeaders();
        Assert.assertTrue("Response headers are not valid", headersValid);
    }

    @And("User validates that response status code is {int}")
    public void userValidatesStatusCode(int expectedStatusCode) {
        boolean statusCodeValid = apiUtils.validateStatusCode(expectedStatusCode);
        Assert.assertTrue("Response status code is not " + expectedStatusCode + ". Actual: " +
                response.getStatusCode(), statusCodeValid);
    }

    // POST Request Steps
    @Given("User prepares POST request with order payload")
    public void userPreparesPostRequest() {
        // Create the order request with sample data
        orderRequest = createSampleOrderRequest();
        Assert.assertNotNull("Order request is null", orderRequest);
    }

    @When("User sends POST request")
    public void userSendsPostRequest() {
        response = apiUtils.sendPostRequest(FrameworkConfig.API_POST_ENDPOINT, orderRequest);
        Assert.assertNotNull("POST request response is null", response);
    }

    @And("User validates customer name is {string}")
    public void userValidatesCustomerName(String expectedName) {
        String actualName = (String) apiUtils.getResponseField("parsedBody.customer.name");
        Assert.assertNotNull("Customer name is not in response", actualName);
        Assert.assertEquals("Customer name does not match", expectedName, actualName);
    }

    @And("User validates customer email is {string}")
    public void userValidatesCustomerEmail(String expectedEmail) {
        String actualEmail = (String) apiUtils.getResponseField("parsedBody.customer.email");
        Assert.assertNotNull("Customer email is not in response", actualEmail);
        Assert.assertEquals("Customer email does not match", expectedEmail, actualEmail);
    }

    @And("User validates customer phone is {string}")
    public void userValidatesCustomerPhone(String expectedPhone) {
        String actualPhone = (String) apiUtils.getResponseField("parsedBody.customer.phone");
        Assert.assertNotNull("Customer phone is not in response", actualPhone);
        Assert.assertEquals("Customer phone does not match", expectedPhone, actualPhone);
    }

    @And("User validates customer address city is {string}")
    public void userValidatesCustomerAddressCity(String expectedCity) {
        String actualCity = (String) apiUtils.getResponseField("parsedBody.customer.address.city");
        Assert.assertNotNull("Customer address city is not in response", actualCity);
        Assert.assertEquals("Customer address city does not match", expectedCity, actualCity);
    }

    @And("User validates first product name is {string}")
    public void userValidatesFirstProductName(String expectedName) {
        String actualName = (String) apiUtils.getResponseField("parsedBody.items[0].name");
        Assert.assertNotNull("First product name is not in response", actualName);
        Assert.assertEquals("First product name does not match", expectedName, actualName);
    }

    @And("User validates first product price is {double}")
    public void userValidatesFirstProductPrice(double expectedPrice) {
        Number actualPrice = (Number) apiUtils.getResponseField("parsedBody.items[0].price");
        Assert.assertNotNull("First product price is not in response", actualPrice);
        Assert.assertEquals("First product price does not match", expectedPrice, actualPrice.doubleValue(), 0.01);
    }

    @And("User validates second product name is {string}")
    public void userValidatesSecondProductName(String expectedName) {
        String actualName = (String) apiUtils.getResponseField("parsedBody.items[1].name");
        Assert.assertNotNull("Second product name is not in response", actualName);
        Assert.assertEquals("Second product name does not match", expectedName, actualName);
    }

    @And("User validates second product quantity is {int}")
    public void userValidatesSecondProductQuantity(int expectedQuantity) {
        Integer actualQuantity = (Integer) apiUtils.getResponseField("parsedBody.items[1].quantity");
        Assert.assertNotNull("Second product quantity is not in response", actualQuantity);
        Assert.assertEquals("Second product quantity does not match", expectedQuantity, actualQuantity.intValue());
    }

    @And("User validates payment method is {string}")
    public void userValidatesPaymentMethod(String expectedMethod) {
        String actualMethod = (String) apiUtils.getResponseField("parsedBody.payment.method");
        Assert.assertNotNull("Payment method is not in response", actualMethod);
        Assert.assertEquals("Payment method does not match", expectedMethod, actualMethod);
    }

    @And("User validates payment amount is {double}")
    public void userValidatesPaymentAmount(double expectedAmount) {
        Number actualAmount = (Number) apiUtils.getResponseField("parsedBody.payment.amount");
        Assert.assertNotNull("Payment amount is not in response", actualAmount);
        Assert.assertEquals("Payment amount does not match", expectedAmount, actualAmount.doubleValue(), 0.01);
    }

    @And("User validates payment currency is {string}")
    public void userValidatesPaymentCurrency(String expectedCurrency) {
        String actualCurrency = (String) apiUtils.getResponseField("parsedBody.payment.currency");
        Assert.assertNotNull("Payment currency is not in response", actualCurrency);
        Assert.assertEquals("Payment currency does not match", expectedCurrency, actualCurrency);
    }

    @And("User validates shipping method is {string}")
    public void userValidatesShippingMethod(String expectedMethod) {
        String actualMethod = (String) apiUtils.getResponseField("parsedBody.shipping.method");
        Assert.assertNotNull("Shipping method is not in response", actualMethod);
        Assert.assertEquals("Shipping method does not match", expectedMethod, actualMethod);
    }

    @And("User validates order status is {string}")
    public void userValidatesOrderStatus(String expectedStatus) {
        String actualStatus = (String) apiUtils.getResponseField("parsedBody.order_status");
        Assert.assertNotNull("Order status is not in response", actualStatus);
        Assert.assertEquals("Order status does not match", expectedStatus, actualStatus);
    }
    private OrderRequest createSampleOrderRequest() {
        OrderRequest request = new OrderRequest();

        request.order_id = "12345";
        request.order_status = "processing";
        request.created_at = "2024-11-07T12:00:00Z";

        OrderRequest.Customer customer = new OrderRequest.Customer();
        customer.name = "Jane Smith";
        customer.email = "janesmith@example.com";
        customer.phone = "1-987-654-3210";

        OrderRequest.Address address = new OrderRequest.Address();
        address.street = "456 Oak Street";
        address.city = "Metropolis";
        address.state = "NY";
        address.zipcode = "10001";
        address.country = "USA";

        customer.address = address;
        request.customer = customer;

        OrderRequest.Item item1 = new OrderRequest.Item();
        item1.product_id = "A101";
        item1.name = "Wireless Headphones";
        item1.quantity = 1;
        item1.price = 79.99;

        OrderRequest.Item item2 = new OrderRequest.Item();
        item2.product_id = "B202";
        item2.name = "Smartphone Case";
        item2.quantity = 2;
        item2.price = 15.99;

        request.items = List.of(item1, item2);

        OrderRequest.Payment payment = new OrderRequest.Payment();
        payment.method = "credit_card";
        payment.transaction_id = "txn_67890";
        payment.amount = 111.97;
        payment.currency = "USD";

        request.payment = payment;

        OrderRequest.Shipping shipping = new OrderRequest.Shipping();
        shipping.method = "standard";
        shipping.cost = 5.99;
        shipping.estimated_delivery = "2024-11-15";

        request.shipping = shipping;

        return request;
    }
}