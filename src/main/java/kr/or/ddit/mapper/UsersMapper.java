package kr.or.ddit.mapper;

import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.UsersVo;

@Mapper
public interface UsersMapper {

	// userId로 사용자 정보를 가져옴(로그인) - select
	public UsersVo findByUsername(long userId);

	// 관리자인지 여부 확인(관리자 일경우 등록버튼 활성화)
	public int isAdmin(Long userId);

	// 학번, 사번을 이용하여 이름 가져오기
	public String getUserName(Long userId);

	// 교수인지 권한 체크
	public String roleProfessor(Long userId);

	// 마이페이지 -> 이미지 업로드
	public int mypageImgUpload(UsersVo usersVo);

	// 파일그룹번호 가져오기
	public Long getFileGroupNoById(Long userId);

	// DB에 저장된 pw 가져오기
	public String getPasswordByUserId(Long userId);

	// 비번 업데이트
	public int updatePassword(Map<String, Object> param);
	
	// 학교인지 권한 체크
	public String roleSchool(Long userId);

	// 권한(ROLE_STUDENT, ROLE_PROFESSOR, ROLE_SCHOOL, ROLE_ADMIN)
	public String role(Long userId);

}
