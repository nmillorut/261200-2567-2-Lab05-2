public static void main(String[] args) {

    // User john
    User john = new User("John", 1957, 1, 16);
    john.displayInfo();
    john.displayHappyBirthday();

    System.out.println("\n");

    // Admin nicolas
    Admin nicolas = new Admin("Nicolas", 1964, 1, 16);
    nicolas.displayInfo();
    nicolas.displayHappyBirthday();

    System.out.println("\n");

    // Overloaded methods
    nicolas.displayInfo(true);
    System.out.println("\n");
    nicolas.displayInfo(false);
}
