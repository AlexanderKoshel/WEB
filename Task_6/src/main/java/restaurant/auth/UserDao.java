package restaurant.auth;
import restaurant.db.ConnectionProvider;
import java.sql.*;
public record UserDao(ConnectionProvider connections) {
 public record User(long id,String login,String role){}
 public void register(String login,String password) throws Exception {
  if(login==null||!login.matches("[A-Za-z0-9_]{3,80}")||password==null||password.length()<8||password.length()>128)throw new IllegalArgumentException();
  try(var lease=connections.borrow();var s=lease.connection().prepareStatement("INSERT INTO users(login,password_hash,role) VALUES(?,?,'USER')")){
   s.setString(1,login);s.setString(2,Passwords.hash(password));s.executeUpdate();
  }
 }
 public User authenticate(String login,String password) throws Exception {
  if(login==null||password==null||password.length()>128)return null;
  try(var lease=connections.borrow();var s=lease.connection().prepareStatement("SELECT id,login,password_hash,role FROM users WHERE login=?")){
   s.setString(1,login);try(var rs=s.executeQuery()){if(rs.next()&&Passwords.matches(password,rs.getString("password_hash")))return new User(rs.getLong("id"),rs.getString("login"),rs.getString("role"));return null;}
  }
 }
}
