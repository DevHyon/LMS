package kr.or.ddit.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import kr.or.ddit.mapper.UsersMapper;
import kr.or.ddit.vo.UsersVo;
import lombok.extern.slf4j.Slf4j;

//스프링 시큐리티에서 사용자 정보를 가져오는 인터페이스(UserDetailsService)
@Slf4j
@Service
public class UserDetailServiceImpl implements UserDetailsService {

	//1. TblUsersMapper를 DI
	@Autowired
	UsersMapper usersMapper;
	
	//사용자 이름(email)으로 사용자의 정보를 가져오는 메서드
	//스프링 시큐리티에서는 사용자아이디를 username이라고 함 비밀번호를 password
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Long userId;
		try {
			userId = Long.valueOf(username);
		} catch (NumberFormatException e) {
			throw new UsernameNotFoundException("userId 형식이 잘못되었습니다: " + username);
		}
		
		UsersVo usersVo = usersMapper.findByUsername(userId);
		if(usersVo == null) throw new UsernameNotFoundException("사용자 없음 : " + userId);
		
		
		return new CustomUser(usersVo);
	}

}
