package payloads;
import java.util.Date;
import java.util.List;
import java.util.Random;
import com.github.javafaker.Faker;
import pojo.*;

public class Payloads {

 public static final Faker faker = new Faker();
 public static final String categories[] = {"electronic", "fashion", "books", "food", "mobile"};

 public static Random random = new Random();

 // product payload

 public static Product productPayload() {
  String name = faker.commerce().productName();
  double price = Double.parseDouble(faker.commerce().price());
  String description = faker.lorem().sentence();
  String imageUrl = "https://i.pravatar.cc/100";
  String category = categories[random.nextInt(categories.length)];

  Product pr = new Product(name, price, description, category, imageUrl);
  return pr;

 }

// user payload


 public static User userPayload() {
  //name
  String firstname = faker.name().firstName();
  String lastname = faker.name().lastName();

  Name name = new Name(firstname, lastname);

  //location
  String lat = faker.address().latitude();
  String lng = faker.address().longitude();

  GeoLocation location = new GeoLocation(lat, lng);


  //Address

  String city = faker.address().city();
  String street = faker.address().streetName();
  int number = random.nextInt(100);
  String zipcode = faker.address().zipCode();
  Address address = new Address(city, street, number, zipcode, location);


  //User
  String email = faker.internet().emailAddress();
  String username = faker.name().username();
  String password = faker.internet().password();
  String phonenumber = faker.phoneNumber().cellPhone();

  User user = new User(email, username, password, name, address, phonenumber);

  return user;

 }

 // cart payload

 public static Cart cartPayload(int userId)
 {
  Faker faker = new Faker();

  // userId
     userId = faker.number().numberBetween(1, 100);

  // date
  Date date = faker.date().past(10, java.util.concurrent.TimeUnit.DAYS);

  // product object
  CartProduct cartProduct = new CartProduct(
          faker.number().numberBetween(1, 50),   // productId
          faker.number().numberBetween(1, 5)     // quantity

  );

  // product list
  List<CartProduct> products = List.of(cartProduct);

Cart cart= new Cart(userId,date, (List<CartProduct>) cartProduct);
  return  cart;


 }

 // auth payload

 public static Auth authPayload()
 {

  String username= faker.name().username();
  String password =faker.internet().password();

 Auth auth= new Auth(username,password);

 return auth;

 }

}

