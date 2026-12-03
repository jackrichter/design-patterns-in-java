/// # ***Single Responsibility Principle (SRP)***
static class User {
    String email;

    public void setEmail(String email) {
        this.email = email;
    }
}

public static class UserSettings{
    private User user;
    private SecurityService security;

    public UserSettings(User user, SecurityService securityService) {   // <- Obs. Dependency Injection!
        this.user = user;
        this.security = securityService;
    }

    public void changeEmail(String email) {
        if (security.hasAccess(user)) {
            user.setEmail(email);
            System.out.println("Email changed");
        } else {
            System.out.println("Access denied");
        }
    }
}

static class SecurityService{
    public boolean hasAccess(User user) {
        // Logic...
        return true;
    }
}

static void main(String[] args) {
    User user = new User();
    user.setEmail("test@test.com");

    UserSettings userSettings = new UserSettings(user, new SecurityService());
    userSettings.changeEmail("new@test.com");
}


