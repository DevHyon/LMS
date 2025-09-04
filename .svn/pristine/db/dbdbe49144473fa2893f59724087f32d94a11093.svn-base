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
	
	.list-box {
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
	
	.table {
		width: 100%;
		border-collapse: collapse;
		margin-top: 10px
	}
	
	.table th, .table td {
		border-bottom: 1px solid #eef1f6;
		padding: 12px 8px;
		text-align: left
	}
	
	.table th {
		color: #6e7c95;
		font-weight: 600;
		background: #f7f9fd
	}
	
	.title-link {
		text-decoration: none;
		color: #2b3966
	}
	
	.title-link:hover {
		text-decoration: underline
	}
	
	.search-row {
		display: flex;
		gap: 8px;
		margin: 6px 0 14px
	}
	
	.search-row input {
		flex: 1;
		border: 1px solid #dfe6f1;
		border-radius: 8px;
		padding: 8px 10px
	}
	
	/* 페이징 처리 시작 */
    .paging {
        display: flex;
        justify-content: center;
        align-items: center;
        margin: 28px 0 6px 0;
        gap: 4px;
        font-size: 15px;
        user-select: none;
    }
    .paging a, .paging span {
        display: inline-block;
        min-width: 35px;
        height: 35px;
        line-height: 35px;
        text-align: center;
        border-radius: 8px;
        background: #f0f2f5;
        color: #333;
        text-decoration: none;
        font-weight: 500;
        transition: background 0.18s, color 0.18s;
        margin: 0 2px;
        box-shadow: 0 1px 2px rgba(0,0,0,0.03);
        border: none;
        cursor: pointer;
    }
    .paging a:hover {
        background: #263238;
        color: #fff;
    }
    .paging .active {
        background: #546e7a;
        color: #fff;
        font-weight: bold;
        pointer-events: none;
        cursor: default;
    }
    /* 페이징 처리 끝 */
</style>

<%-- 공통 변수 --%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="lecId" value="${not empty detail.lecId ? detail.lecId : (not empty lecture.lecId ? lecture.lecId : param.lecId)}" />
<c:set var="courseName" value="${not empty detail.subName ? detail.subName : (not empty lecture.subName ? lecture.subName : param.subName)}" />
<c:choose>
	<c:when test="${role eq 'ROLE_PROFESSOR'}">
		<c:url var="listUrl" value="/professor/myLectureDetail/notice">
			<c:param name="lecId" value="${lecId}" />
		</c:url>
	</c:when>
	<c:when test="${role eq 'ROLE_STUDENT'}">
		<c:url var="listUrl" value="/student/myLectureDetail/notice">
			<c:param name="lecId" value="${lecId}" />
		</c:url>
	</c:when>
</c:choose>
<c:url var="newUrl" value="/professor/myLectureDetail/notice/noticeInsert">
	<c:param name="lecId" value="${lecId}" />
</c:url>

<div class="detail-wrap">

	<!-- ★ top-box: CRUD 어디서든 동일하게 고정 사용 -->
	<div class="top-box">
		<div style="display: flex; justify-content: space-between; align-items: center; gap: 10px">
			<div class="page-title">
				강의 공지사항 <span style="font-size: .95rem; color: #6e7c95">(과목: ${subName}, 시간표: ${schedule})</span>
			</div>
			<div class="actions">
				<c:choose>
					<c:when test="${role eq 'ROLE_PROFESSOR'}">
						<a class="btn" href="${ctx}/professor/myLectureDetail?lecId=${lecId}&userId=${userId}">
							← 목록으로 </a>
					</c:when>
					
					<c:when test="${role eq 'ROLE_STUDENT'}">
						<a class="btn"
							href="${ctx}/student/myLectureDetail?lecId=${lecId}&userId=${userId}">
							← 목록으로 </a>
					</c:when>
				</c:choose>

				<c:if test="${role eq 'ROLE_PROFESSOR'}">
					<a class="btn primary" href="${newUrl}">공지 등록</a>
				</c:if>
			</div>
		</div>
	</div>

	<div class="list-box">
		<form method="get" action="${listUrl}" class="search-row">
			<input type="hidden" name="lecId" value="${lecId}">
			<input type="text" name="lecTitle" value="${param.lecTitle}" placeholder="제목 검색">
			<button class="btn primary" type="submit">검색</button>
		</form>

		<table class="table">
			<thead>
				<tr>
					<th style="width: 80px">번호</th>
					<th>제목</th>
					<th style="width: 140px">작성자</th>
					<th style="width: 140px">등록일</th>
					<th style="width: 80px">조회 수</th>
					<th style="width: 100px">첨부파일</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="list" items="${noticeList}" varStatus="vs">
					<c:choose>
						<c:when test="${role eq 'ROLE_PROFESSOR'}">
							<c:url var="viewUrl" value="/professor/myLectureDetail/notice/noticeDetail">
								<c:param name="lecId" value="${lecId}" />
								<c:param name="lecNoticeNo" value="${list.lecNoticeNo}" />
							</c:url>
						</c:when>
						<c:when test="${role eq 'ROLE_STUDENT'}">
							<c:url var="viewUrl" value="/student/myLectureDetail/notice/noticeDetail">
								<c:param name="lecId" value="${lecId}" />
								<c:param name="lecNoticeNo" value="${list.lecNoticeNo}" />
							</c:url>
						</c:when>
					</c:choose>
					<tr>
						<td>${vs.index + 1}</td>
						<td><a class="title-link" href="${viewUrl}"><c:out value="${list.lecTitle}" /></a></td>
						<td><c:out value="${list.userName}" /></td>
						<td><fmt:formatDate value="${list.lecCreatedAt}" pattern="yyyy-MM-dd" /></td>
						<td>${list.cnt}</td>
						<!-- 첨부파일 아이콘 -->
			            <td style="text-align: center;">
			                <c:if test="${not empty list.fileGroupNo}">
			                    📎
			                </c:if>
			            </td>
					</tr>
				</c:forEach>
				<c:if test="${empty noticeList}">
					<tr>
						<td colspan="5" style="text-align: center; color: #8a98b5; padding: 24px">등록된 공지가 없습니다.</td>
					</tr>
				</c:if>
			</tbody>
		</table>

		<!-- 페이징 처리 -->
		<div class="paging">
		    <c:if test="${paging.totalPage > 1}">
		        <c:if test="${paging.page > 1}">
		            <a href="?page=1&lecId=${lecId}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&laquo;</a>
		            <a href="?page=${paging.page-1}&lecId=${lecId}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&lt;</a>
		        </c:if>
		        <c:forEach var="i" begin="${paging.startPage}" end="${paging.endPage}">
		            <c:choose>
		                <c:when test="${i == paging.page}">
		                    <span class="active">${i}</span>
		                </c:when>
		                <c:otherwise>
		                    <a href="?page=${i}&lecId=${lecId}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">${i}</a>
		                </c:otherwise>
		            </c:choose>
		        </c:forEach>
		        <c:if test="${paging.page < paging.totalPage}">
		            <a href="?page=${paging.page+1}&lecId=${lecId}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&gt;</a>
		            <a href="?page=${paging.totalPage}&lecId=${lecId}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&raquo;</a>
		        </c:if>
		    </c:if>
		</div>
		<!-- 페이징 처리 끝 -->
		
	</div>
</div>
