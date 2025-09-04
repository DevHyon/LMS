package kr.or.ddit.service.impl;

import org.springframework.stereotype.Service;

import kr.or.ddit.mapper.RefreshTokenMapper;
import kr.or.ddit.service.RefreshTokenService;
import kr.or.ddit.vo.RefreshTokenVO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {
	
	private final RefreshTokenMapper refreshTokenMapper;

	@Override
	public RefreshTokenVO findByRefreshToken(String refreshToken) {
		return refreshTokenMapper.findByRefreshToken(refreshToken);
	}

}
