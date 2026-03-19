class AuthService {
    static User login(String e, String p) {
        for (User u : DataStore.users)
            if (u.email.equals(e) && u.password.equals(p))
                return u;
        return null;
    }
}