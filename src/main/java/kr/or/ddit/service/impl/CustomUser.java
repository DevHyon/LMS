package kr.or.ddit.service.impl;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import kr.or.ddit.vo.UsersVo;

//사용자가 유저를 정의함
//tblUsersVO(select결과)정보를 User(스프링 시큐리티에서 정의된 유저) 객체 정보에 연계하여 넣어줌
//CustomUser의 객체 = principal
public class CustomUser extends User {

	/* User 클래스의 프로퍼티
	private String password;
	private final String username;
	private final Set<GrantedAuthority> authorities;
	...
	private final boolean enabled;	
	 */
	private UsersVo usersVo;
	
	public CustomUser(String username, String password, Collection<? extends GrantedAuthority> authorities) {
		super(username, password, authorities);
	}
	//return tblUsersVO == null?null:new CustomUser(tblUsersVO);
	public CustomUser(UsersVo usersVo) {
		//사용자가 정의한 (select한) TblUsersVO 타입의 객체 tblUsersVO를
		//스프링 시큐리티에서 제공해주고 있는 UsersDetails 타입으로 변환
		//회원정보를 보내줄테니 이제부터 프링이 너가 관리해줘
		super(String.valueOf(usersVo.getUserId()), usersVo.getUserPassword(),
				List.of(new SimpleGrantedAuthority(usersVo.getUserRole())));
		this.usersVo = usersVo;
	}

	public UsersVo getUsersVo() {
		return usersVo;
	}

	public void setUsersVo(UsersVo usersVo) {
		this.usersVo = usersVo;
	}
	
	
	
}










