package kr.or.ddit.vo;

import lombok.Data;

@Data
public class PagingVo {
	
	private int page;          // 현재 페이지
    private int totalCount;    // 전체 데이터 수
    private int totalPage;     // 전체 페이지 수
    private int startRow;      // 시작 row (DB)
    private int endRow;        // 끝 row (DB)
    private int pageBlock = 5; // 페이지 블록 개수 (1~5, 6~10)
    private int startPage;     // 시작 페이지 번호
    private int endPage;       // 끝 페이지 번호
    private int rowPerPage = 6; // 한 페이지당 글 수

    public PagingVo(int page, int totalCount) {
        this.page = page;
        this.totalCount = totalCount;
        this.totalPage = (int)Math.ceil((double)totalCount / rowPerPage);

        this.startRow = (page - 1) * rowPerPage + 1;
        this.endRow = startRow + rowPerPage - 1;

        this.startPage = ((page - 1) / pageBlock) * pageBlock + 1;
        this.endPage = startPage + pageBlock - 1;
        if (endPage > totalPage) endPage = totalPage;
    }
    
}
