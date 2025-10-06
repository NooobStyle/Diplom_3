package ApiUtils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {
    private static final RequestSpecification spec;

    static {
        spec = new RequestSpecBuilder()
                .setBaseUri("https://stellarburgers.nomoreparties.site")
                .build();
    }

    public static RequestSpecification getSpec() {
        return spec;
    }
}
