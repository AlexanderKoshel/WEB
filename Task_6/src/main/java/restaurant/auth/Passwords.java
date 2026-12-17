package restaurant.auth;
import java.security.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;
public final class Passwords {
 private static byte[] derive(String password,byte[] salt) throws Exception {
  var spec=new PBEKeySpec(password.toCharArray(),salt,600000,256);
  try{return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();}finally{spec.clearPassword();}
 }
 public static String hash(String password) throws Exception {
  byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);
  return Base64.getEncoder().encodeToString(salt)+":"+Base64.getEncoder().encodeToString(derive(password,salt));
 }
 public static boolean matches(String password,String hash) throws Exception {
  var parts=hash.split(":");return MessageDigest.isEqual(Base64.getDecoder().decode(parts[1]),derive(password,Base64.getDecoder().decode(parts[0])));
 }
}
