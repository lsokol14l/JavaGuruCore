package lesson24HashCode;

import java.time.LocalDate;

public class Practise {
  public static void main(String[] args) {
    Manager manager = new Manager();
    manager.addNewUser(new UserPractise("misha", "12l54", LocalDate.of(2020, 10, 10)));
    manager.addNewUser(new UserPractise("vanya", "goule", LocalDate.now()));
    manager.addNewUser(new UserPractise("petr", "pokemon", LocalDate.of(2021, 10, 10)));
    manager.addNewUser(new UserPractise("ira", "root", LocalDate.of(2022, 10, 10)));
    manager.addNewUser(new UserPractise("kira", "test", LocalDate.of(2023, 10, 10)));

    manager.login("misha", "12l54");

  }
}
