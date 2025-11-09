package lesson24HashCode;

import java.time.LocalDate;
import java.util.Objects;

public class UserPractise {
  private String login;
  private String password;
  private LocalDate createdDate;

  public UserPractise(String login, String password, LocalDate createdDate) {
    this.login = login;
    this.password = password;
    this.createdDate = createdDate;
  }

  public UserPractise(String login) {
    this.login = login;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public LocalDate getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(LocalDate createdDate) {
    this.createdDate = createdDate;
  }

  public String getLogin() {
    return login;
  }

  public void setLogin(String login) {
    this.login = login;
  }

  @Override
  public String toString() {
    return "UserPractise{"
        + "login='"
        + login
        + '\''
        + ", password='"
        + password
        + '\''
        + ", createdDate='"
        + createdDate
        + '\''
        + '}';
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    UserPractise that = (UserPractise) o;
    return Objects.equals(login, that.login)
        && Objects.equals(password, that.password)
        && Objects.equals(createdDate, that.createdDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(login, password, createdDate);
  }
}
