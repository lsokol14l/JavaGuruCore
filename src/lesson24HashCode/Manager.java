package lesson24HashCode;

import java.util.HashMap;

public class Manager {
  HashMap<String, UserPractise> users = new HashMap<>();

  public boolean addNewUser(UserPractise user) {
    if (users.containsKey(user.getLogin())) {
      System.out.println("Пользователь с логином " + user.getLogin() + " уже существует.");
      return false;
    } else {
      System.out.println(user.getLogin() + " вы успешно зарегистрировались.");
      users.put(user.getLogin(), user);
      return true;
    }
  }

  public boolean login(String login, String password) {
    if (!users.containsKey(login)) {
      System.out.println("Не верный логин.");
      return false;
    } else if (users.get(login).getPassword().equals(password)) {
      System.out.println("Вы успешно вошли в аккаунт!");
      return true;
    } else {
      System.out.println("Неверный логин или пароль.");
      return false;
    }
  }

  public boolean deleteUser(String login) {
    if (users.containsKey(login)) {
      users.remove(login);
      System.out.println("Пользователь с логином " + login + " удален.");
      return true;
    } else {
      System.out.println("Пользователя с логином " + login + " не существует.");
      return false;
    }
  }

  public void getAllUsers() {}

  public void getAllUsers(String sortCriterion) {}

  boolean editUser(UserPractise user) {
    String login = user.getLogin();

    if (!users.containsKey(login)) {
      System.out.println("Пользователь с логином " + login + " не существует.");
      return false;
    } else {
      users.replace(login, user);
      System.out.println("Пользователь с логином " + login + " изменен.");
      return true;
    }
  }
}
