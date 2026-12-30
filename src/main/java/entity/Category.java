package entity;

// Сущность категории товара для CategoryDao/TovarDao: идентификатор и название

public class Category {
    public int id;
    public String name;

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
