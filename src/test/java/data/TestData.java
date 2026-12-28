package data;

import java.util.*;

public final class TestData {
    private TestData() {
    }

    public static final String[] NAMES = {"Sauce Labs Backpack", "Sauce Labs Bike Light", "Sauce Labs Bolt T-Shirt", "Sauce Labs Fleece Jacket", "Sauce Labs Onesie", "Test.allTheThings() T-Shirt (Red)"};
    public static final double[] PRICES = {29.99, 9.99, 15.99, 49.99, 7.99, 15.99};

    public static Object[][] loginErrors() {
        return new Object[][]{{"", "", "Epic sadface: Username is required"}, {"standard_user", "", "Epic sadface: Password is required"}, {"standard_user", "wrong_pass", "Epic sadface: Username and password do not match any user in this service"}, {"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."}};
    }

    public static Object[][] sorting() {
        return new Object[][]{{"Name (A to Z)", Comparator.comparing(model.Product::getName)}, {"Name (Z to A)", Comparator.comparing(model.Product::getName).reversed()}, {"Price (low to high)", Comparator.comparingDouble(model.Product::getPrice)}, {"Price (high to low)", Comparator.comparingDouble(model.Product::getPrice).reversed()}};
    }

    public static Object[][] imageUsers() {
        return new Object[][]{{"standard_user", false}, {"problem_user", true}};
    }

    public static Object[][] checkoutErrors() {
        return new Object[][]{{"", "", "", "Error: First Name is required"}, {"Sara", "", "", "Error: Last Name is required"}, {"Sara", "Ali", "", "Error: Postal Code is required"}};
    }
}
