package dto;

import com.github.javafaker.Faker;

public class AccountFactory {

    public static Account getAccount(String rating, String ownership,String customerPriority){
        Faker faker = new Faker();
        return new Account(
                faker.company().name(),
                faker.phoneNumber().phoneNumber(),
                faker.phoneNumber().phoneNumber(),
                rating,
                faker.company().url(),
                ownership,
                faker.address().streetAddress(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().state(),
                customerPriority
        );
    }
}
