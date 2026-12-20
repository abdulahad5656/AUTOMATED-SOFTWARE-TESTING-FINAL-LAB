
package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("the cart is empty")
    public void theCartIsEmpty() {
        assertNotNull(world.cart);
        assertEquals(0.0, world.cart.getSubtotal(), 0.001);
    }

    @When("the customer adds {int} unit(s) of {string}")
    public void customerAddsItem(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @When("the customer removes {string}")
    public void customerRemovesItem(String item) {
        world.cart.removeItem(item);
    }

    @Then("the cart should contain {string}")
    public void cartShouldContain(String item) {
        assertTrue(world.cart.containsItem(item));
    }

    @Then("the cart should not contain {string}")
    public void cartShouldNotContain(String item) {
        assertFalse(world.cart.containsItem(item));
    }

    @Then("the quantity of {string} should be {int}")
    public void checkQuantity(String item, int quantity) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the cart total should be {double}")
    public void checkTotal(double expectedTotal) {
        assertEquals(expectedTotal, world.cart.getTotal(), 0.001);
    }

    @Then("the subtotal should be {double}")
    public void checkSubtotal(double expectedSubtotal) {
        assertEquals(expectedSubtotal, world.cart.getSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {double}")
    public void checkShipping(double expectedShipping) {
        assertEquals(expectedShipping, world.cart.getShipping(), 0.001);
    }

    @Given("the customer adds {int} units of {word} if needed")
    public void addItemsIfNeeded(int quantity, String item) {
        if (quantity > 0) {
            world.cart.addItem(item, quantity);
        }
    }

    @Then("the discounted subtotal should be {double}")
    public void checkDiscountedSubtotal(double expected) {
        assertEquals(expected,
                world.cart.getDiscountedSubtotal(), 0.001);
    }

    @When("the customer adds these items")
    public void addItemsUsingDataTable(DataTable dataTable) {

        List<Map<String, String>> rows =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {

            String item = row.get("item");

            int quantity = Integer.parseInt(
                    row.get("quantity"));

            world.cart.addItem(item, quantity);
        }
    }

    @ParameterType("\\$\\d+(?:\\.\\d{2})?")
    public Double money(String value) {
        return Double.parseDouble(value.substring(1));
    }

    @Then("the subtotal amount should be {money}")
    public void checkSubtotalMoney(Double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("the final amount should be {money}")
    public void checkTotalMoney(Double expected) {
        assertEquals(expected, world.cart.getTotal(), 0.001);
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {

            String message = "Step failed in scenario: "
                    + scenario.getName();

            System.out.println(message);

            scenario.attach(
                    message,
                    "text/plain",
                    "Failure Details"
            );
        }
    }
}
