package Api_Test;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class AllureFilter {
    @BeforeClass
    public void setUpFliter(){
        RestAssured.filters(new AllureRestAssured());
    }
}
