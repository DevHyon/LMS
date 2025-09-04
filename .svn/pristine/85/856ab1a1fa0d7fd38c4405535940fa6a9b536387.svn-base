package kr.or.ddit.mapper;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.RefreshTokenVO;

@Mapper
public interface RefreshTokenMapper {
	
	// userId를 파라미터로 받아서 RefreshTokenVO를 리턴
	RefreshTokenVO findByUserId(Long userId);

	// refreshToken 값을 파라미터로 받아서 RefreshTokenVO를 리턴
	RefreshTokenVO findByRefreshToken(String refreshToken);

}
