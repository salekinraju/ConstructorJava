public class User {

        String username;
        String email;
        int age;

        User(){
                this.username = "Salekin";
                this.email = "salekin@gmail.com";
                this.age = 28;
        }
        User(String userName) {
                this.username = userName;
                this.email = "simat@gmail.com";
                this.age = 22;
        }
        User(String userName, String emailId) {
                this.username = userName;
                this.email = emailId;
                this.age = 34;
        }
        User(String userName, String emailId, int ageOfUser) {
                this.username = userName;
                this.email = emailId;
                this.age = ageOfUser;
        }

}
