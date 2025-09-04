package kr.or.ddit.vo;

import lombok.Data;

@Data
public class ScheduleVo {

	// 강의 등록할 때 과목 유형 가져오는 컬럼
	private String codeId;
	private String codeName;

}
