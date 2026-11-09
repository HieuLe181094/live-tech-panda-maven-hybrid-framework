package utilities;

import net.datafaker.Faker;

public class FakerNet {
    public Faker faker = new Faker();

    public static FakerNet getFaker(){
        return new FakerNet();
    }

    public String getEmailAddress() {
        return faker.internet().emailAddress().replace("@", System.currentTimeMillis() + "@");
    }

    public String getFirstName(){
        return faker.name().firstName();
    }

    public String getLastName(){
        return  faker.name().lastName();
    }

    // mật khẩu tối thiểu 8 ký tự, có ít nhất 3 trong 4 nhóm:
    // chữ hoa, chữ thường, số, ký tự đặc biệt
    public String getPassword() {
        return "Test@" + faker.number().digits(6);
    }

    public String getNickname() {
        return faker.name().firstName()
                + faker.number().digits(4);
    }
}
