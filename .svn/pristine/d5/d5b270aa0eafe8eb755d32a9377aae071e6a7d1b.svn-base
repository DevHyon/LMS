<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:choose>
    <c:when test="${role eq 'ROLE_PROFESSOR'}">
        <jsp:include page="../include/headerProfessor.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_STUDENT'}">
        <jsp:include page="../include/headerStudent.jsp" />
    </c:when>
</c:choose>


<style>
.detail-wrap {
    max-width: 1100px;
    margin: 36px auto 0;
    padding: 0 12px
}
.top-box {
    background: #fff;
    border: 1px solid #e9edf2;
    border-radius: 14px;
    box-shadow: 0 2px 16px #e4eefd2f;
    padding: 22px 24px;
    margin-bottom: 18px
}
.page-title {
    font-size: 1.4rem;
    font-weight: 800;
    color: #243150
}
.detail-box {
    background: #fff;
    border: 1px solid #e9edf2;
    border-radius: 14px;
    box-shadow: 0 2px 16px #e4eefd2f;
    padding: 18px
}
.actions {
    display: flex;
    gap: 8px;
    align-items: center
}
.btn {
    border: 1px solid #d7deea;
    background: #f5f7fb;
    border-radius: 8px;
    padding: 8px 12px;
    color: #3a4977;
    text-decoration: none;
    display: inline-block
}
.btn.primary {
    background: #2e7be6;
    color: #fff;
    border-color: #2e7be6
}
.notice-header {
    border-bottom: 1px solid #eef1f6;
    padding-bottom: 10px;
    margin-bottom: 16px;
}
.notice-title {
    font-size: 1.2rem;
    font-weight: 700;
    margin-bottom: 6px;
    color: #2b3966;
}
.notice-meta {
    font-size: 0.9rem;
    color: #6e7c95;
}
.notice-content {
    line-height: 1.6;
    margin-bottom: 20px;
    white-space: pre-line;
}
.notice-files a {
    display: block;
    margin-bottom: 4px;
    color: #2e7be6;
    text-decoration: none;
}
.notice-files a:hover {
    text-decoration: underline;
}
</style>

<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="lecId" value="${param.lecId}" />

<div class="detail-wrap">

    <!-- 상단 -->
    <div class="top-box">
        <div style="display: flex; justify-content: space-between; align-items: center; gap: 10px">
            <div class="page-title">공지사항 상세</div>
            <div class="actions">
                <c:choose>
                    <c:when test="${role eq 'ROLE_PROFESSOR'}">
                        <a class="btn" href="${ctx}/professor/myLectureDetail/notice?lecId=${lecId}">← 목록으로</a>
                        <a class="btn primary" href="${ctx}/professor/myLectureDetail/notice/noticeUpdate?lecId=${lecId}&lecNoticeNo=${notice.lecNoticeNo}">수정</a>
                        <a class="btn" href="${ctx}/professor/myLectureDetail/notice/noticeDelete?lecId=${lecId}&lecNoticeNo=${notice.lecNoticeNo}" onclick="return confirm('삭제하시겠습니까?');">삭제</a>
                    </c:when>
                    <c:when test="${role eq 'ROLE_STUDENT'}">
                        <a class="btn" href="${ctx}/student/myLectureDetail/notice?lecId=${lecId}">← 목록으로</a>
                    </c:when>
                </c:choose>
            </div>
        </div>
    </div>

    <!-- 상세 내용 -->
    <div class="detail-box">
        <div class="notice-header">
            <div class="notice-title"><c:out value="${notice.lecTitle}" /></div>
            <div class="notice-meta">
                작성자: <c:out value="${notice.userName}" /> |
                등록일: <fmt:formatDate value="${notice.lecCreatedAt}" pattern="yyyy-MM-dd" /> |
                조회: ${notice.cnt}
            </div>
        </div>

        <div class="notice-content">
            <c:out value="${notice.lecContent}" />
        </div>

        <c:if test="${not empty fileList}">
            <div class="notice-files">
                <strong>첨부파일</strong>
                <c:forEach var="file" items="${fileList}">
					<c:choose>
		                <c:when test="${role eq 'ROLE_PROFESSOR'}">
		                    <!-- 교수용 다운로드 -->
		                    <form action="${ctx}/professor/downloadFile.do" method="get" style="display:inline;">
		                        <input type="hidden" name="fileId" value="${file.fileId}" />
		                        <input type="hidden" name="fileGroupNo" value="${fileGroupNo}" />
		                        <button type="submit" class="btn" style="padding: 4px 15px; font-size: 13px; background:#ececec; color:#222;">
		                            ${file.fileOriginalName}
		                        </button>
		                    </form>
		                </c:when>
		                
		                <c:when test="${role eq 'ROLE_STUDENT'}">
		                    <!-- 학생용 다운로드 -->
		                    <form action="${ctx}/student/downloadFile.do" method="get" style="display:inline;">
		                        <input type="hidden" name="fileId" value="${file.fileId}" />
		                        <input type="hidden" name="fileGroupNo" value="${fileGroupNo}" />
		                        <button type="submit" class="btn" style="padding: 4px 15px; font-size: 13px; background:#ececec; color:#222;">
		                            ${file.fileOriginalName}
		                        </button>
		                    </form>
		                </c:when>
		            </c:choose>
                </c:forEach>
            </div>
        </c:if>
    </div>
</div>
