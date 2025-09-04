package kr.or.ddit.service.impl;

import java.time.Duration;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.config.jwt.TokenProvider;
import kr.or.ddit.service.RefreshTokenService;
import kr.or.ddit.service.TokenService;
import kr.or.ddit.service.UsersService;
import kr.or.ddit.vo.RefreshTokenVO;
import kr.or.ddit.vo.UsersVo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TokenServiceImpl implements TokenService {

	@Autowired
	TokenProvider tokenProvider;
	
	@Autowired
	RefreshTokenService refreshTokenService;
	
	@Autowired
	UsersService usersService;
	
	//전달받은 리프레시 토큰으로 토큰 유효성 검사를 진행하고, 유효한 토큰일 때 리프레시
	//	토큰으로 사용자 ID를 찾음. 마지막으로는 사용자 ID로 사용자를 찾은 후에 토큰 제공자의 
	//	generateToken() 메서드를 호출해서 새로운 액세스 토큰을 생성함
	@Override
	public String createNewAccessToken(String refreshToken) {
		//토큰 유효성 검사에 실패하면 예외 발생
		if(!this.tokenProvider.validToken(refreshToken)) {//false -> ! -> true
			throw new IllegalArgumentException("Unexpected token");
		}
		
		RefreshTokenVO refreshTokenVO = this.refreshTokenService.findByRefreshToken(refreshToken);
		Long userId = refreshTokenVO.getUserId();
		//createNewAccessToken->userId : 5
		log.info("createNewAccessToken->userId : " + userId);

		UsersVo usersVo = this.usersService.findByUserId(userId);
		/*
		tblUsersVO : TblUsersVO(id=5, email=musicajae23@gmail.com, password=test, 
			createdAt=Tue Nov 19 12:24:36 KST 2024, updatedAt=null)
		 */
		log.info("createNewAccessToken -> usersVo : " + usersVo);
		
		//access토큰 생성 및 리턴
		//유효일시 처리 => 2시간
		Date expiration = new Date(new Date().getTime() + Duration.ofHours(2).toMillis());
		return this.tokenProvider.makeToken(expiration, usersVo);
	}

}





