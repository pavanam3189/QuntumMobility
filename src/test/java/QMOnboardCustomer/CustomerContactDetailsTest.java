package QMOnboardCustomer;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerContactDetailsTest {

@Test
    public void createcustomercontactdetails(){

    Response response= RestAssured.given()
            .baseUri("http://10.10.10.61:8081/qm/cam/api/accounts/demographics/createOrDraft")
            .contentType(ContentType.JSON)
            .body("{\n" +
                    "    \"accountType\": \"PERSONAL\",\n" +
                    "    \"revenueCategory\": \"REVENUE\",\n" +
                    "    \"paymentModel\": \"PREPAID\",\n" +
                    "    \"visitor\": false,\n" +
                    "    \"visitorStartDate\": null,\n" +
                    "    \"visitorEndDate\": null,\n" +
                    "    \"firstName\": \"nuthan\",\n" +
                    "    \"middleName\": \"\",\n" +
                    "    \"lastName\": \"kumar P\",\n" +
                    "    \"emailList\": [\n" +
                    "        {\n" +
                    "            \"emailAddress\": \"qatoll99@gmail.com\",\n" +
                    "            \"confirmEmailAddress\": \"qatoll99@gmail.com\",\n" +
                    "            \"isPrimaryEmail\": true\n" +
                    "        }\n" +
                    "    ],\n" +
                    "    \"phoneList\": [\n" +
                    "        {\n" +
                    "            \"phoneNumber\": \"5454744525\",\n" +
                    "            \"isPrimaryPhone\": true,\n" +
                    "            \"countryCode\": \"+1\",\n" +
                    "            \"phoneType\": \"PHONENUM\"\n" +
                    "        }\n" +
                    "    ],\n" +
                    "    \"attributes\": {\n" +
                    "        \"FirstResponder\": false,\n" +
                    "        \"GroundTransport\": false,\n" +
                    "        \"mkk\": false\n" +
                    "    },\n" +
                    "    \"addressList\": [\n" +
                    "        {\n" +
                    "            \"addressType\": \"MAILING\",\n" +
                    "            \"addressline1\": \"Madhapur\",\n" +
                    "            \"addressline2\": \"\",\n" +
                    "            \"city\": \"ATK\",\n" +
                    "            \"state\": \"AK\",\n" +
                    "            \"country\": \"US\",\n" +
                    "            \"zipCode\": \"45784\",\n" +
                    "            \"primaryAddressType\": true,\n" +
                    "            \"isprimaryAddress\": true,\n" +
                    "            \"sameAddressForBilling\": true,\n" +
                    "            \"sameAddressForMailing\": false,\n" +
                    "            \"sameAddressForShipping\": true\n" +
                    "        }\n" +
                    "    ],\n" +
                    "    \"isDraft\": false\n" +
                    "}"


            )
            .post();
    Assert.assertEquals(response.getStatusCode(), 200);


}

}
