package kr.or.ddit.mapper;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.FileGroupVo;

@Mapper
public interface FileMapper {
	
	// 오늘 날짜 기준으로 FILE_GROUP_NO의 "일일 일련번호"를 자동으로 생성
	public int insertFileGroup(FileGroupVo fileGroupVo);
	
	// 파일 그룹에 맞는 파일 상세 테이블 insert
	public int insertFileDetail(FileDetailVo fileDetailVo);
	
	// fileId로 파일정보 조회
	public FileDetailVo getFileDetail(FileDetailVo vo);

	// 기존에 첨부파일이 DB에 있는지 확인
	public Long checkFileGroupNo(Long orgFileGroupNo);

	// 주차별 동영상 상세에 필요한 fileDetailVo로 가져오기
	public FileDetailVo videoDetailFile(Long fileGroupNo);

	// fileGroupNo로 파일 상세 정보 가져오기
	public FileDetailVo getFileDetailByNo(Long fileGroupNo);
	

}
