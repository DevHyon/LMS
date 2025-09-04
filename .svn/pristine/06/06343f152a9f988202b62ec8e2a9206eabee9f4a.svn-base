package kr.or.ddit.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.SubVo;

@Mapper
public interface SubMapper {
	
	// 과목코드 중복 검색
	public int subCodeSearch(String subCode);

	// 과목 등록
	public int subInsertForm(SubVo subVo);

	// 초기 과목 전체 리스트
	public List<SubVo> list(SubVo vo);

	// 과목별 공지사항 과목이름 가져오기
	public String subName(String lecId);

	// 과목 이름 가져오기(WebSocket 알림보낼 때 필요)
	public String getSubName(Long userId, String lecId);

}
