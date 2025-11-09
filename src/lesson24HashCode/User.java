package lesson24HashCode;

import java.util.Objects;

public class User {
    private int age;
    private String name;
    private String lastName;

    public User(int i, String arbizik1, String axe) {
        this.age = age;
        this.name = name;
        this.lastName = lastName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return age == user.age && Objects.equals(name, user.name) && Objects.equals(lastName, user.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, name, lastName);
    }
}
