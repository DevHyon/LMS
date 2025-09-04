package kr.or.ddit.controller;

import java.time.Duration;
import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.or.ddit.config.jwt.TokenProvider;
import kr.or.ddit.service.TokenService;
import kr.or.ddit.service.impl.CustomUser;
import kr.or.ddit.service.impl.UserDetailServiceImpl;
import kr.or.ddit.vo.CreateAccessTokenRequestVO;
import kr.or.ddit.vo.CreateAccessTokenResponseVO;
import kr.or.ddit.vo.UsersVo;
import lombok.extern.slf4j.Slf4j;

//데이터만 리턴(jsp는 리턴 안함)
@Slf4j
@RestController
public class TokenApiController {

	// 시큐리티 영역
	@Autowired
	AuthenticationManager authenticationManager;

	// 토큰영역
	@Autowired
	TokenProvider tokenProvider;

	// 로그인
	// org.springframework.security.core.userdetails.UserDetailsService;
	@Autowired
	UserDetailsService userDetailsService;

	// 사용자로그인(TBL_USERS + TBL_USERS_AUTH)
	@Autowired
	UserDetailServiceImpl userDetailServiceImpl;

	// 전달받은 리프레시 토큰으로 토큰 유효성 검사를 진행하고, 유효한 토큰일 때 리프레시
	// 토큰으로 사용자 ID(5)를 찾음.
	// 마지막으로는 사용자 ID로 사용자를 찾은 후에 토큰 제공자(tokenProvider)의
	// generateToken() 메서드를 호출해서 새로운 액세스 토큰을 생성함
	@Autowired
	TokenService tokenService;

	// 암호화
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;

	// ResponseEntity -> 데이터 + HttpStatus 상태코드
	// ResponseEntity 없으면 데이터만 응답
	// CreateAccessTokenResponseVO -> private String accessToken;
	// CreateAccessTokenRequestVO -> private String refreshToken;

	public TokenApiController() {
	}

	@PostMapping("/api/token")
	public ResponseEntity<CreateAccessTokenResponseVO> createNewAccessToken(
			@RequestBody CreateAccessTokenRequestVO request) {
		log.info("createNewAccessToken->request : " + request);

		// refreshToken=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.e..
		// refreshToken->REFRESH_TOKEN테이블을 검색->id(5)를 찾음->TBL_USERS 테이블을 검색
		// -> tblUsersVO를 리턴->새로운 accessToken을 생성(2시간 짜리)
		String newAccessToken = this.tokenService.createNewAccessToken(request.getRefreshToken());

		// HttpStatus : Http 응답 상태 코드(서버->클라이언트)
		return ResponseEntity.status(HttpStatus.CREATED).body(new CreateAccessTokenResponseVO(newAccessToken));
	}

	/*
	 * 1. accessToken이 유효할 때 -> expire(만료일) 일이 오늘 이상일 때 -> token 모달을 띄우기 -> 로그인 처리
	 * 2. accessToken이 무효할 때 -> expire(만료일) 일이 오늘 미만일 때 -> 로그인 모달 -> token 모달 -> 로그인
	 * 처리
	 */
	// JSON String{barer:asfdlfkdjfdsl}
	// JSON.stringify를 생략한 데이터이므로 RequestBody를 생략
	@PostMapping("/api/check")
	public String checkToken(String barer) {
		log.info("checkToken->barer : " + barer);

		// 1.barer가 null이 아니면
		if (barer != null && barer != "") {
			// 1-1. 유효한경우 valid리턴
			if (this.tokenProvider.validToken(barer)) {
				return "valid";
			} else {
				// 1-2. 무효한경우 invalid리턴
				return "invalid";
			}
		} else {
			// 2.barer가 null이면 invalid리턴
			return "invalid";
		}
	}

	// 로그인 + accessToken키 발급
	// eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJjaGVtdXNpY0BuYXZlci5jb20iLCJpYXQiOjE3NTIxOTY3MDgsImV4cCI6MTc1MzQwNjMwNywic3ViIjoidGVzdEB0ZXN0LmNvbSIsImlkIjowfQ.fnOV76cEjoulAzqpkd0orSTnWVW1q79oocnKV3P71h4
	@PostMapping("/api/login")
	public String login(@RequestBody UsersVo request, HttpServletRequest req, HttpServletResponse resp) {
		log.info("TokenApicontroller->login->request : " + request);

		// 유효일자 : 오늘 + 14일까지
		Date expiration = new Date(new Date().getTime() + Duration.ofDays(14).toMillis());
		log.info("api/login -> expiration : " + expiration);

		// 1. 사용자가 입력한 비밀번호(java)
		String password = request.getUserPassword();
		log.info("api/login -> password : " + password);
//		password = this.bCryptPasswordEncoder.encode(password);

		try {
			Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUserId(), password));
			
			CustomUser user = (CustomUser) this.userDetailServiceImpl.loadUserByUsername(String.valueOf(request.getUserId()));
			UsersVo usersVo = user.getUsersVo();
			// 2. DB의 비밀번호($2a$10$LN1KINPT3Xik8CMhf1qb.emu2ZrvwJPN/8A0ueJCZdPJ1T88B2IPq)
			log.info("TokenApicontroller -> login -> usersVo : " + usersVo);

			// 사용자비번과 DB비번과 일치하는지 여부 체킹(true : 일치, false : 불일치)
			boolean result = this.bCryptPasswordEncoder.matches(password, usersVo.getUserPassword());
			log.info("TokenApicontroller -> login -> result : " + result);

			if (result) {// 일치하면 accessToken 응답
				String token = tokenProvider.makeToken(expiration, request);
				log.info("token : " + token);

				// jakarta.servlet.http.Cookie.Cookie
				Cookie cookie = new Cookie("accessToken", token);
//				cookie.setMaxAge(60 * 60 * 24 * 1);// 1일
				cookie.setMaxAge(5);
				// 응답객체(resp)에 넣어서 크롬의 쿠키저장소에 넣자
				resp.addCookie(cookie);

				return token;
			} else {// 불일치하면 null응답
				log.info("password랑 DB 저장된값의 값이 다름!!!");
				return null;
			}
		} catch (Exception ex) {
			log.info(ex.getMessage());
			return null;
		}
	}

	/*
	 * 요청URI : /api/token/login 요청파라미터 : JSON
	 * String{barer=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.
	 * eyJpc3MiOiJjaGVtdXNpY0BuYXZlci5jb20iLCJpYXQiOjE3NDE2NTYzNDgsImV4cCI6MTc0Mjg2NTk0OCwic3ViIjoiY2hlbXVzaWNAbmF2ZXIuY29tIiwiaWQiOjB9
	 * .qHA40iYUsUgqrj1bp5b7MHopNTN0KGtPjzBFSuOBE68) 요청방식 : post
	 */
	@PostMapping("/api/token/login")
	public UsersVo tokenLogin(@RequestBody Map<String, Object> map) {
		log.info("tokenLogin->map : " + map);

		// tokenString -> authentication 변환
		Authentication authentication = this.tokenProvider.getAuthentication(map.get("barer").toString());
		String email = ((UserDetails) authentication.getPrincipal()).getUsername();

		((UserDetails) authentication.getPrincipal()).getAuthorities().forEach(auth -> log.info(auth.getAuthority()));
		log.info("tokenLogin->email : " + email);

		// 사용자로그인*******
		// UserDetails
		// ㄴUser
		// ㄴCustomUser
		// ㄴTblUsersVO
		CustomUser user = (CustomUser) this.userDetailServiceImpl.loadUserByUsername(email);
		UsersVo usersVo = user.getUsersVo();
		// 2. DB의 비밀번호($2a$10$LN1KINPT3Xik8CMhf1qb.emu2ZrvwJPN/8A0ueJCZdPJ1T88B2IPq)
		log.info("TokenApicontroller->login->usersVo : " + usersVo);

		return usersVo;
	}

	/*
	 * 요청URI : /api/cookie/login 요청파라미터 : request{요청정보 + 쿠키들} 요청방식 : post
	 */
	@PostMapping("/api/cookie/login")
	public UsersVo apiCookieLogin(HttpServletRequest request) {

		// request 객체에 들어있는 쿠키들을 꺼내보자
		Cookie[] cookies = request.getCookies() == null ? null : request.getCookies();

		// 엑세스 토큰 값
		String accessToken = "";

		// 쿠키의 개수만큼 반복
		for (int i = 0; i < cookies.length; i++) {
			Cookie thisCookie = cookies[i];

			// Cookie cookie = new Cookie("accessToken", token);
			if (thisCookie.getName().equals("accessToken")) {
				// 쿠키의 값을 담자
				accessToken = thisCookie.getValue();

				// 쿠키 유효성(validation) 검증
				if (accessToken != null && this.tokenProvider.validToken(accessToken)) {// 통과
					// tokenString -> authentication 변환
					Authentication authentication = this.tokenProvider.getAuthentication(accessToken);
					// username : 사용자 아이디(email)
					String userId = ((UserDetails) authentication.getPrincipal()).getUsername();
					log.info("cookieLogin -> userId : " + userId);

					// authorities : 권한들
					((UserDetails) authentication.getPrincipal()).getAuthorities()
							.forEach(auth -> log.info(auth.getAuthority()));
					
					CustomUser user = (CustomUser) this.userDetailServiceImpl.loadUserByUsername(userId);
					UsersVo usersVo = user.getUsersVo();
					// 2. DB의 비밀번호($2a$10$LN1KINPT3Xik8CMhf1qb.emu2ZrvwJPN/8A0ueJCZdPJ1T88B2IPq)
					log.info("TokenApicontroller->login->usersVo : " + usersVo);
					// 데이터
					return usersVo;
				} // end if
			} // end if
		} // end for

		return null;
	}// end apiCookieLogin

	// 로그아웃
	// 세션 invalidate + 쿠키(accessToken) 제거
	@PostMapping("/api/logout")
	public String logout(HttpServletRequest request, HttpServletResponse response) {
		HttpSession session = request.getSession();
		// 로그아웃 처리(장바구니가 있다면 비워짐)
		session.invalidate();

		Cookie[] cookies = request.getCookies();

		for (Cookie cookie : cookies) {
			if (cookie.getName().equals("accessToken")) {
				// 쿠키 제거
				cookie.setMaxAge(0);

				response.addCookie(cookie);
			}
		}

		return "success";
	}
}
