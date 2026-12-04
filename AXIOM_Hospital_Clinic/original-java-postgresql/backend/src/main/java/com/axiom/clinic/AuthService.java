package com.axiom.clinic;
import io.jsonwebtoken.*;import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;import org.springframework.beans.factory.annotation.Value;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.transaction.annotation.Transactional;
import java.time.*;import java.util.*;import java.nio.charset.StandardCharsets;import java.security.*;
@Service
public class AuthService {
 public UserRepository users(){return users;}public RefreshRepository refresh(){return refresh;}public ResetRepository reset(){return reset;}public org.springframework.security.crypto.password.PasswordEncoder passwords(){return passwords;}
 final UserRepository users;final RefreshRepository refresh;final ResetRepository reset;final PasswordEncoder passwords;final javax.crypto.SecretKey key;
 public AuthService(UserRepository u,RefreshRepository r,ResetRepository t,PasswordEncoder p,@Value("${clinic.jwt-secret}") String secret){users=u;refresh=r;reset=t;passwords=p;if(secret.length()<32)throw new IllegalArgumentException("JWT_SECRET must be at least 32 characters");key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
 public Map<String,Object> safe(ClinicUser u){return Map.of("id",u.id,"name",u.name,"email",u.email,"phone",Objects.toString(u.phone,""),"roles",u.roles,"active",u.active);}
 public String access(ClinicUser u){return Jwts.builder().subject(u.id.toString()).issuedAt(new Date()).expiration(Date.from(Instant.now().plusSeconds(900))).signWith(key).compact();}
 public ClinicUser verify(String token){try{Long id=Long.valueOf(Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject());return users.findById(id).filter(u->u.active).orElse(null);}catch(Exception e){return null;}}
 public String random(){byte[] b=new byte[32];new SecureRandom().nextBytes(b);return Base64.getUrlEncoder().withoutPadding().encodeToString(b);}
 public static String hash(String value){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8)));}catch(Exception e){throw new IllegalStateException(e);}}
 public String issueRefresh(ClinicUser u){String token=random();RefreshToken t=new RefreshToken();t.userId=u.id;t.tokenHash=hash(token);t.expiresAt=Instant.now().plusSeconds(604800);refresh.save(t);return token;}
 @Transactional public ClinicUser rotate(String token){RefreshToken t=refresh.findByTokenHash(hash(token)).orElseThrow(()->new ApiError.Problem(401,"Session expired. Please log in."));if(t.revoked||t.expiresAt.isBefore(Instant.now()))throw new ApiError.Problem(401,"Session expired. Please log in.");t.revoked=true;refresh.save(t);return users.findById(t.userId).filter(u->u.active).orElseThrow(()->new ApiError.Problem(401,"Account unavailable."));}
}
