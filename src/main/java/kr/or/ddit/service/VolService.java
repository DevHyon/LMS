package kr.or.ddit.service;

import java.util.List;
import java.util.Map;

import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.VolApplyVo;
import kr.or.ddit.vo.VolVo;

public interface VolService {

	// 봉사활동 목록
	public List<VolVo> volList(Map<String, Object> param);
	
	// 봉사활동 등록 폼 파일 처리
	public int volFile(VolVo volVo);

	// 봉사활동 상세 정보 가져오기
	public VolVo volDetail(Long volId);

	// 봉사활동 상세 페이지 파일첨부 리스트 가져오기
	public List<FileDetailVo> fileList(long volFileGroupNo);

	// 봉사활동 수정페이지에서 fileId, fileGroupNo를 사용한 첨부파일 비동기 삭제처리
	public boolean deleteFileById(FileDetailVo vo);
	
	// 봉사활동 수정 폼 파일 처리
	public int volFileUpdate(VolVo volVo);

	// 봉사활동 수정 폼에서 첨부파일 삭제했을때 FILE_DETAIL 테이블에서 fileGroupNo 갯수 세기 
	public int fileGroupNoCount(long fileGroupNo);

	// 봉사활동 수정 폼에서 첨부파일 삭제했을때 fileGroupNoCount가 0일때 FILE_GROUP 테이블에서 fileGroupNo 삭제
	public boolean deleteFileGroupNo(long fileGroupNo);

	// 봉사활동 전체 데이터 수 조회
	public int boardCount();

	// 학생 봉사 신청
	public int volApply(VolApplyVo volApplyVo);

	// 학생이 신청한 봉사활동 목록
	public List<VolApplyVo> volApplyList(Map<String, Object> param);

	// 내가 신청한 봉사 목록 삭제 처리
	public void cancelApply(Long userId, Long volId);

	// 봉사활동 해당 게시글 삭제
	public int volDelete(long volId);


}
