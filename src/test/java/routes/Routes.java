// step 1
// This is the Routes Class, here we will keep all the end points and base url,
// public - so that  variable can be accessed throughout the project
// static - so that we can call the variable directly with class name no need to create object
// final - since the value is not going to change
// only variable - this class will only have variables no methods
// when ever we have to add a new module then we will start from routes class by defining all the endpoints

package routes;

public class Routes {

    public static final String BASE_URL="https://fakestoreapi.com";

    // All the end points of product module

    public static final String GET_ALL_PRODUCTS="/products";
    public static final String GET_PRODUCT_BY_ID="/products/{id}";
    public static final String GET_PRODUCT_WITH_LIMIT="/products?limit={limit}";
    public static final String GET_PRODUCT_SORTED="/products?sort={order}";
    public static final String GET_ALL_CATEGORY="/products/categories";
    public static final String GET_PRODUCT_BY_CATEGORY="/products/category/{category}";
    public static final String CREATE_PRODUCT="/products";
    public static final String UPDATE_PRODUCT="/products/{id}";
    public static final String DELETE_PRODUCT="/products/{id}";

    // All the end points of user module

    public static final String GET_ALL_USERS = "/users";
    public static final String GET_USER_BY_ID = "/users/{id}";
    public static final String GET_USERS_WITH_LIMIT = "/users?limit={limit}";
    public static final String GET_USERS_SORTED = "/users?sort={order}";
    public static final String CREATE_USER = "/users";
    public static final String UPDATE_USER = "/users/{id}";
    public static final String DELETE_USER = "/users/{id}";

    // All the end points of cart module

    public static final String GET_ALL_CARTS = "/carts";
    public static final String ADD_A_NEW_CART = "/carts";
    public static final String GET_A_SINGLE_CART = "/carts/{id}";
    public static final String UPDATE_CART = "/carts/{id}";
    public static final String DELETE_CART = "/carts/{id}";

    // All the end points of auth module

    public static final String LOGIN = "/auth/login";




}
