public class Session {
    private static User loggedUser;

    public static void login(User user) {
        loggedUser = user;
    }

    public static User getUser() {
        return loggedUser;
    }

    public static boolean isAdmin() {
        return loggedUser != null && loggedUser.getRole().equals("ADMIN");
    }

    public static void logout() {
        loggedUser = null;
    }
}
