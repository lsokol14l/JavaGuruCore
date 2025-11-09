package lesson24HashCode;

import java.util.Objects;

public class lesson24 {
  public static void main(String[] args) {
    User arsenyi1 = new User(1, "arbizik1", "axe");
    User arsenyi2 = new User(1, "arbizik1", "axe");
    User arsenyi3 = null;

    System.out.println(arsenyi1.equals(arsenyi2));
    System.out.println(arsenyi1.hashCode() == arsenyi2.hashCode());
    System.out.println(Objects.equals(arsenyi1.hashCode(), arsenyi2.hashCode()));
    System.out.println(arsenyi1.equals(arsenyi3));
    // хуйня, давай не будем пытаться вызывать методы у null обьекта, хорошо?
    System.out.println(Objects.equals(arsenyi1.hashCode(), arsenyi3.hashCode()));
    System.out.println(arsenyi1.hashCode() == arsenyi3.hashCode());

  }
}
