package kr.or.ddit.service;

import kr.or.ddit.vo.UsersVo;

public interface UsersService {
	
	// 토큰 로그인 서비스 추가하기
	public UsersVo findByUserId(Long userId);

	// 관리자인지 여부 확인(관리자 일경우 등록버튼 활성화)
	public boolean isAdmin(Long userId);
	
	// 학번, 사번으로 이름 가져오기
	public String getUserName(Long userId);

	// 교수인지 권한 체크
	public boolean roleProfessor(Long userId);

	// 마이페이지 이미지 업로드 파일처리
	public int mypageFile(UsersVo usersVo);
	
	// 학교인지 권한 체크
	public boolean roleSchool(Long userId);
	
	// 권한(ROLE_STUDENT, ROLE_PROFESSOR, ROLE_SCHOOL, ROLE_ADMIN)
	public String role(Long userId);
}
