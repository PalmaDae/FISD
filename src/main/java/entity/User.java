package entity;

// Сущность пользователя для работы с сессией, ролями и фильтрами

public class User {
    private String role;

    public String getRole() {
        return role;
    }

    public User(String role) {
        this.role = role;
    }
}
