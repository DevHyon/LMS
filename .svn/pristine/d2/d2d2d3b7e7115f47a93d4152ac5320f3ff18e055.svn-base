package kr.or.ddit.config.jwt;

import java.time.Duration;
import java.util.Collections;
import java.util.Date;
import java.util.Set;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Header;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import kr.or.ddit.vo.UsersVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
애노테이션RequiredArgsConstructor : 필드 중에서 final이나 애노테이션NonNull이 붙은 필드만 파라미터로 받는 생성자를 자동으로 만들어주는 애노테이션
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TokenProvider {
	
	private final JwtProperties jwtProperties;
	
	public String generateToken(UsersVo usersVo, Duration expiredAt) {
		Date now = new Date();
		
		return makeToken(new Date(now.getTime() + expiredAt.toMillis()), usersVo);
	}

	
	/*
	토큰을 생성하는 메서드. 인자는 만료시간, 유저 정보를 받음.
	이 메서드에서는 set 계열의 메서드를 통해 여러 값을 지정함. 
	헤더는 typ(타입), 내용은 iss(발급자), iat(발급일시), 
		ext(만료 일시), sub(토큰 제목)이, 클레임에는 유저 ID를 지정함
	토큰을 만들 때는 프로퍼티즈 파일에 선언해둔 비밀값(jwt.secret_key=study-springboot)
	과 함께 HS256 방식으로 암호화함
	private String issuer;
	private String secretKey;
	 */
	// 1. JWT 토큰 생성 메서드
	//						만료 일자,    로그인 때 사용된 회원 VO
	public String makeToken(Date expiry, UsersVo usersVo) {
		
		String userId = String.valueOf(usersVo.getUserId());

		log.info("makeToken->userId : " + userId);
		
		Date now = new Date();
		
		return Jwts.builder()
				   .setHeaderParam(Header.TYPE, Header.JWT_TYPE) //헤더 typ:JWT
				   .setIssuer(jwtProperties.getIssuer()) //suekhyon@naver.com
				   .setIssuedAt(now)	//토큰내용 중 iat : 현재시간
				   .setExpiration(expiry) //exp:expiry 멤버 변숫값 : 토큰 만료시간
				   .setSubject(userId)// 내용 sub : 토큰 제목은 유저의 학번 or 사번
				   .claim("role", usersVo.getUserRole()) //클레임 role : 유저 userRole(ROLE_STUDENT, ROLE_PROFESSOR,...)
				   //서명 : 비밀값과 함께 해시값을 HS256 방식으로 암호화(비밀키 : study-springboot)
				   .signWith(SignatureAlgorithm.HS256, jwtProperties.getSecretKey())
				   .compact();
	}
	
	
	/*
	토큰이 유효한지 검증하는 메서드. 프로퍼티즈 파일에 선언한 비밀값과 함게 토큰 복호화를 진행함.
	만약 복호화 과정에서 에러가 발생하면 유효하지 않은 토큰이므로 false를 반환하고 
		아무 에러도 발생하지 않으면 true를 반환함
	#토큰 발급자
	jwt.issuer=musicajae23@gmail.com
	# JWT 키 (여러 문자가 섞일수록 안전하다)
	jwt.secret_key=study-springboot
	
	token : Jwts 스타일의 문자열
	Jwts.parser에 의해 객체가 됨
	 */
	// 2. JWT 토큰 유효성 검증 메서드
	public boolean validToken(String token) {
		try {
			//jsonString{"userId":"20250001","userName":"홍석현"}
			/*
			 * JSON Object{
			 * 	"userId":"20250001",
			 *  "userName":"홍석현"
			 * }
			 */
			//J/S : JSON.parser(jsonString);
			Jwts.parser()
				.setSigningKey(jwtProperties.getSecretKey())	// 비밀키로 복호화
				.parseClaimsJws(token);
			
			return true;
		}catch (Exception e) {	// 복호화 과정에서 에러 나면 유효하지 않은 토큰
			return false;
		}
	}
	
	/*
	토큰을 받아 인증 정보를 담은 객체 Authentication을 반환하는 메서드임.
	프로퍼티즈 파일에 저장한 비밀값으로 토큰을 복호화(암호->글자)한 뒤 클레임을 가져오는 private 메서드인 
	getClaims()를 호출해서
	클레임 정보를 반환받아 사용자 이메일이 들어 있는 토큰 제목 sub(이메일 : 아이디)와 토큰 기반으로 인증(로그인) 정보를 생성함.
	이 때 UsernamePasswordAuthenticationToken의 첫 인자로 들어가는 
	User는 프로젝트에서 만든 UsersVO 클래스가 아닌
	스프링 시큐리티에서 제공하는 객체인 User 클래스를 임포트해야 함
	
	[JSON Object]
	let data = {
	  "id":"20250001",
	  "name":"홍석현"
	}
	
	!serialize
	[JSON.stringify(data)]
	String str = "id=20250001,name=홍석현";
	
	!deserialize
	[let data = JSON.parse(str)]
	data{
	  "id":"20250001",
	  "name":"홍석현"
	}
	 */
	// 3. 토큰 기반으로 인증 정보를 가져오는 메서드
	// React 서버인 node.js서버(프론트엔드) -> Spring 서버인 내장 tomcat의 스프링시큐리티로 이관(백엔드)
	public Authentication getAuthentication(String token) {
		Claims claims = getClaims(token);
		String role = (String) claims.get("role");
		
		//1. Set<GrantedAuthority> authorities : User(스프링 시큐리티에서 정의된 유저)의 프로퍼티
		//2. Collections.singleton(new SimpleGrantedAuthority("ROLE_MEMBER")) :
		//		스프링 시큐리티에게 token을 통해서 로그인하는 사용자의 권한을 알려줌
		Set<GrantedAuthority> authorities =
				Collections.singleton(new SimpleGrantedAuthority(role));
		
		//org.springframework.security.core.userdetails.User
		//claims.getSubject() : 20250001(학번 or 사번)
		return new UsernamePasswordAuthenticationToken(
				new org.springframework.security.core.userdetails.User(claims.getSubject(), "", authorities),token ,authorities);
	}
	
	
	/*
	토큰 기반으로 사용자 ID를 가져오는 메서드임. 프로퍼티즈 파일에 저장한 비밀값으로 토큰을 복호화한 다음
	클레임을 가져오는 private 메서드인 getClaims()를 호출해서 클레임 정보를
	반환받고 클레임에서 id 키로 저장된 값을 가져와 반환함
	 */
	// 4. 토큰 기반으로 유저 ID를 가져오는 메서드
	public Long getUserId(String token) {
		Claims claims = getClaims(token); //복호화(String -> Claims)
		long userId = Integer.parseInt(claims.getSubject());
		
		return userId;
	}
	

	/*5. 클레임 조회 및 처리
	private String issuer;
	private String secretKey;
	매개변수 token = iss=suekhyon@naver.com, sub=suekhyon@naver.com, iat=2025/03/10T10:47:13...;
	리턴타입 claims{
		"iss":"suekhyon@naver.com",
		"sub":"suekhyon@naver.com",
		"iat":"2025/03/10T10:47:13",
		..
	}
	
	parsing : 구문분석 + 의미분석
	 */
	private Claims getClaims(String token) {
		return Jwts.parser()		// 클레임 조회
			   .setSigningKey(this.jwtProperties.getSecretKey())
			   .parseClaimsJws(token)
			   .getBody();
	}
}














