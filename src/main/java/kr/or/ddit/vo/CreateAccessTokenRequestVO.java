package kr.or.ddit.vo;

import lombok.Data;


//access토큰이 만료되었으므로 
//refresh 토큰을 통해
//새로운 access 토큰 생성을 요청
@Data
public class CreateAccessTokenRequestVO {
	//refreshToken
	private String refreshToken;
}
