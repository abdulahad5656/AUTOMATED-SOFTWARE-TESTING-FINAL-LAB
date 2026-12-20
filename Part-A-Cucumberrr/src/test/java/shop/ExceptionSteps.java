
package shop;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.*;

public class ExceptionSteps {

    private final World world;

    public ExceptionSteps(World world) {
        this.world = world;
    }

    @When("the customer tries to add {int} unit(s) of {string}")
    public void customerTriesToAdd(int quantity, String item) {

        world.caughtException = null;

        try {
            world.cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @Then("the error message should be {string}")
    public void checkErrorMessage(String expectedMessage) {

        assertNotNull(world.caughtException,
                "Expected an exception but none was thrown");

        assertEquals(expectedMessage,
                world.caughtException.getMessage());
    }

    @When("the customer applies discount {string}")
    public void applyDiscount(String code) {

        world.caughtException = null;

        if (code.equals("NONE")) {
            return;
        }

        try {
            world.cart.applyDiscount(code);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @Then("the discount result should be {string}")
    public void checkDiscountResult(String result) {

        if (result.equals("Success")) {

            assertNull(world.caughtException);

        } else {

            assertNotNull(world.caughtException);

            assertEquals(result,
                    world.caughtException.getMessage());
        }
    }
}
