package utils;

import com.github.javafaker.Faker;

import java.util.Locale;

public record ShippingAddress(String fullName, String street, String city, String state,
                              String zipCode, String country) {

    public static ShippingAddress random() {
        Faker faker = new Faker(Locale.US);
        return new ShippingAddress(faker.name().fullName(), faker.address().streetAddress(),
                faker.address().city(), faker.address().state(), faker.address().zipCode(), faker.address().country());
    }
}
