// step 2
// This is a pojo class , here we will create payload, from the actual payload we will create variables for the key
// this class will contain all the variables, there getters and setters and constructor.
// We will use encapsulation making all the variable private so that we cannot use them directly but only with the help of getters and setters
// Constructor- We create constructors in POJO classes to initialize request data easily and to support JSON serialization and deserialization in API testing frameworks.
// using pojo class we will create payloads, and this payload will generate the data and pass it to the pojo and that pojo object we will pass as payload


package pojo;

public class Product {

        private String title;
        private double price;
        private String description;
        private String category;
        private String image;

        // Constructor
        public Product(String title, double price, String description, String category, String image) {
            this.title = title;
            this.price = price;
            this.description = description;
            this.category = category;
            this.image = image;
        }

        // Getter and Setter for title
        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        // Getter and Setter for price
        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        // Getter and Setter for description
        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        // Getter and Setter for category
        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        // Getter and Setter for image
        public String getImage() {
            return image;
        }

        public void setImage(String image) {
            this.image = image;
        }
    }


