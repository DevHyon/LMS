<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<c:choose>
    <c:when test="${role eq 'ROLE_PROFESSOR'}">
        <jsp:include page="../include/headerProfessor.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_SCHOOL'}">
        <jsp:include page="../include/headerSchool.jsp" />
    </c:when>
</c:choose>

<style>
    .lecture-container {
        max-width: 100%;
        margin: 40px auto 0 auto;
        background: #fff;
        padding: 32px 30px 38px 30px;
        border-radius: 18px;
        box-shadow: 0 4px 18px rgba(0,0,0,0.08);
    }
    .lecture-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 28px;
    }
    .lecture-title {
        font-size: 2rem;
        color: #183153;
        font-weight: 700;
        letter-spacing: 2px;
    }
    .btn-register {
        background: #356eea;
        color: #fff;
        border: none;
        padding: 10px 28px;
        font-size: 16px;
        border-radius: 8px;
        cursor: pointer;
        font-weight: 600;
        box-shadow: 0 2px 8px rgba(50,110,234,0.11);
        transition: background 0.14s;
    }
    .btn-register:hover {
        background: #2856ba;
    }
    .lecture-table-wrap {
        overflow-x: auto;
    }
    .lecture-table {
        width: 100%;
        border-collapse: collapse;
        background: #fff;
        min-width: 950px;
        border-radius: 10px;
        overflow: hidden;
        box-shadow: 0 2px 10px rgba(0,0,0,0.03);
    }
    .lecture-table th, .lecture-table td {
        text-align: center;
        padding: 11px 8px;
        white-space: nowrap;
    }
    .lecture-table th {
        background: #e8f0fe;
        color: #2351c7;
        font-weight: 600;
        font-size: 15px;
        border-bottom: 1.5px solid #dbeafe;
        min-width: 70px;
    }
    .lecture-table td {
        background: #fafcff;
        color: #333;
        font-size: 15px;
        border-bottom: 1px solid #eaeaea;
    }
    .lecture-table tr:last-child td {
        border-bottom: none;
    }
    @media (max-width: 650px) {
        .lecture-title { font-size: 1.25rem; }
        .btn-register { padding: 8px 12px; font-size: 14px; }
        .lecture-container { padding: 16px 4px; }
        .lecture-table th, .lecture-table td { font-size: 13px; padding: 6px 2px; }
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

<div class="lecture-container">
    <div class="lecture-header">
        <div class="lecture-title">강의 목록</div>
        <c:if test="${role eq 'ROLE_PROFESSOR'}">
        	<button class="btn-register" onclick="location.href='lectureInsert.do'">강의 등록</button>
        </c:if>
    </div>
    <div class="lecture-table-wrap">
        <table class="lecture-table">
            <thead>
                <tr>
                    <th>번호</th>
                    <th>강의코드</th>
                    <th>과목명</th>
                    <th>교수명</th>
                    <th>학과명</th>
                    <th>개설학기</th>
                    <th>강의실</th>
                    <th>정원</th>
                    <th>시간표</th>
                    <th>개강일</th>
                    <th>종강일</th>
                    <th>상태</th>
                    <th>등록자</th>
                    <th>강의일수</th>
                    <th>등록일</th>
                    <th>수정일</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="lecture" items="${lectureList}" varStatus="status">
                    <tr>
                        <td>${lectureList.size() - status.index}</td>
                        <td>${lecture.lecId}</td>
                        <td>${lecture.subName}</td>
                        <td>${lecture.lecProfessorName}</td>
                        <td>${lecture.deptName}</td>
                        <td>${lecture.lecSemester}</td>
                        <td>${lecture.classroomId}</td>
                        <td>${lecture.lecCapacity}</td>
                        <td>${lecture.lecSchedule}</td>
                        <td><fmt:formatDate value="${lecture.lecStartDate}" pattern="yyyy-MM-dd"/></td>
                        <td><fmt:formatDate value="${lecture.lecEndDate}" pattern="yyyy-MM-dd"/></td>
                        <td>
                            <span style="color:${lecture.lecStatus eq 'Y' ? '#2775d4' : '#b32b2b'};font-weight:600;">
                                ${lecture.lecStatus eq 'Y' ? '개설' : '폐강'}
                            </span>
                        </td>
                        <td>${lecture.lecRegistrant}</td>
                        <td>${lecture.lecDays}</td>
                        <td><fmt:formatDate value="${lecture.lecCreatedAt}" pattern="yyyy-MM-dd"/></td>
                        <td><fmt:formatDate value="${lecture.lecUpdatedAt}" pattern="yyyy-MM-dd"/></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty lectureList}">
                    <tr>
                        <td colspan="14" style="color:#999;padding:30px 0;">등록된 강의가 없습니다.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
    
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

