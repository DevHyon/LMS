<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<jsp:include page="../include/headerSchool.jsp" />


<style>
.container {
	max-width: 900px;
	margin: 40px auto 0 auto;
	background: #fff;
	padding: 24px;
	border-radius: 14px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.10);
}

h2 {
	text-align: center;
	margin-bottom: 22px;
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 12px;
	background: #fafbfc;
	border-radius: 12px;
	overflow: hidden;
}

th, td {
	padding: 13px 10px;
	border-bottom: 1px solid #e3e6e8;
	text-align: center;
}

th {
	background: #f0f2f5;
	font-weight: bold;
}

tr:last-child td {
	border-bottom: none;
}

.top-bar {
	margin-bottom: 10px;
	display: flex;
	justify-content: flex-end;
}

.btn-insert {
	background: #546e7a;
	color: #fff;
	padding: 8px 18px;
	border-radius: 10px;
	border: none;
	font-size: 15px;
	cursor: pointer;
	transition: background 0.2s;
}

.btn-insert:hover {
	background: #263238;
}

.clip-icon {
	font-size: 20px;
	color: #666;
}

td.period {
	font-family: 'Segoe UI', Arial, sans-serif;
	letter-spacing: 1px;
}

td.vol-link {
	cursor: pointer;
	color: #1565c0;
	text-decoration: underline;
	font-weight: 500;
	transition: color 0.15s;
}

td.vol-link:hover {
	color: #004ba0;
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
	box-shadow: 0 1px 2px rgba(0, 0, 0, 0.03);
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
<div class="container">
    <h2>봉사활동 목록</h2>
    <div class="top-bar">
    	<c:if test="${role eq 'ROLE_SCHOOL'}">
        	<button class="btn-insert" onclick="location.href='volInsert.do'">+ 봉사활동 등록</button>
        </c:if>
    </div>
    <table>
        <thead>
        <tr>
            <th>번호</th>
            <th>봉사명</th>
            <th>기간</th>
            <th>첨부</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${not empty volunteerList}">
                <c:forEach var="vol" items="${volunteerList}" varStatus="stat">
                    <tr>
                        <td>${paging.totalCount - ((paging.page-1) * paging.rowPerPage) - stat.index}</td>
                        <!-- 봉사명: 클릭 시 상세로 이동 -->
                        <td class="vol-link" onclick="location.href='volDetail.do?volId=${vol.volId}'">${vol.volName}</td>
                        <!-- 기간 -->
                        <td class="period">
                        	<fmt:formatDate value="${vol.volStartDate}" pattern="yyyy-MM-dd"/> ~ <fmt:formatDate value="${vol.volEndDate}" pattern="yyyy-MM-dd"/>
                        </td>
                        <!-- 첨부 -->
                        <td>
                            <c:if test="${not empty vol.volFileGroupNo}">
                                <span class="clip-icon" title="첨부파일 있음">&#128206;</span>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="4">등록된 봉사활동이 없습니다.</td>
                </tr>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
	
	<!-- 페이징 처리 -->
	<div class="paging">
	    <c:if test="${paging.totalPage > 1}">
	        <c:if test="${paging.page > 1}">
	            <a href="?page=1<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&laquo;</a>
	            <a href="?page=${paging.page-1}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&lt;</a>
	        </c:if>
	        <c:forEach var="i" begin="${paging.startPage}" end="${paging.endPage}">
	            <c:choose>
	                <c:when test="${i == paging.page}">
	                    <span class="active">${i}</span>
	                </c:when>
	                <c:otherwise>
	                    <a href="?page=${i}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">${i}</a>
	                </c:otherwise>
	            </c:choose>
	        </c:forEach>
	        <c:if test="${paging.page < paging.totalPage}">
	            <a href="?page=${paging.page+1}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&gt;</a>
	            <a href="?page=${paging.totalPage}<c:if test='${not empty param.searchWord}'> &searchWord=${param.searchWord}</c:if>">&raquo;</a>
	        </c:if>
	    </c:if>
	</div>
	<!-- 페이징 처리 끝 -->
</div>

