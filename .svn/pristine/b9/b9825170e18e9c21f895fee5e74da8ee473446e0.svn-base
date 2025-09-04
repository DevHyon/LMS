package kr.or.ddit.vo;

import lombok.Data;

/*
. 사용자는 로그인을 다시 하지 않고도 인증(로그인) 상태를 유지할 수 
	있어 보안과 사용자 편의성을 모두 높일 수 있음
 */
@Data
 public class RefreshTokenVO {
	//일련번호(P.K)
	private int id;
	//유저ID(TBL_USERS 테이블의 ID 컬럼의 값)
	private Long userId;
	//토큰 값
	private String refreshToken;
	
	//생성자
	public RefreshTokenVO(Long userId, String refreshToken) {
		this.userId = userId;
		this.refreshToken = refreshToken;
	}
	
	public RefreshTokenVO update(String newRefreshToken) {
		this.refreshToken = newRefreshToken;
		return this;
	}
}





