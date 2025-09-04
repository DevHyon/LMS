package kr.or.ddit.config;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.or.ddit.config.jwt.TokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

//엑세스 토큰 값이 담긴 Authorization 헤더값을 가져온 뒤 엑세스 토큰이 유효하다면 인증 정보를 설정해줌
@RequiredArgsConstructor
@Slf4j
public class TokenAuthenticationFilter extends OncePerRequestFilter {
	
	private final TokenProvider tokenProvider;
	private final static String HEADER_AUTHORIZATION = "Authorization";
	private final static String TOKEN_PREFIX = "Bearer ";
	
	@Override
	protected void doFilterInternal(HttpServletRequest req, HttpServletResponse resp
			, FilterChain filterChain) throws ServletException, IOException {
		
		// 1. 요청 헤더의 Authorization 키의 값 조회
		String authorizationHeader = req.getHeader(HEADER_AUTHORIZATION);
		log.info("TokenAuthenticationFilter -> doFilterInternal ->authorizationHeader : " + authorizationHeader);
		
		//2. 가져온 값에서 접두사(Bearer ) 제거
		String token = getAccessToken(authorizationHeader);
		log.info("TokenAuthenticationFilter -> doFilterInternal ->token : " + token);
		
		//3. 가져온 토큰이 유효한지 확인하고, 유효한 때는 인증 정보 설정
		/*
		[SecurityContext]
		인증 객체가 저장되는 보관소임. 여기서 인증 정보가 필요할 때 언제든지 인증 객체를 꺼내 사용할 수 있음. 
		이 클래스는 스레드마다 공간을 할당하는 즉, 스레드 로컬(thread local)에 저장되므로 코드 아무 곳에서나 
		참조할 수 있고, 다른 스레드와 공유하지 않으므로 독립적으로 사용할 수 있음. 
		그리고, 이러한 시큐리티 컨텍스트 객체를 저장하는 객체가 시큐리티 컨텍스트 홀더(security context holder)임
		 */
		if(tokenProvider.validToken(token)) {	//검증 통과(true)
			Authentication authentication = tokenProvider.getAuthentication(token);
			
			//token값을 통해 꺼낸 인증 정보를 인증 활동 중인 시큐리티에게 넘겨줌
			SecurityContextHolder.getContext().setAuthentication(authentication);
		}
		
		filterChain.doFilter(req, resp);
	}

	//가져온 값에서 접두사(Bearer ) 제거
	private String getAccessToken(String authorizationHeader) {
		if(authorizationHeader != null && authorizationHeader.startsWith(TOKEN_PREFIX)) {
			return authorizationHeader.substring(TOKEN_PREFIX.length());
		}
		
		return null;
	}
}







