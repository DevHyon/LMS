<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<%@ include file="../include/headerSchool.jsp" %>

<!-- 생략 ... header.jsp 포함, 스타일 ... -->

<style>
    .container {
        max-width: 900px;
        margin: 60px auto;
        background-color: #fff;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    }
    h2 {
        text-align: left;
        margin-bottom: 24px;
        display: block;
    }
    .search-box {
        display: flex;
        gap: 8px;
        margin-bottom: 18px;
        align-items: center;
    }
    .search-box input[type="text"] {
        flex: 1;
        padding: 10px;
        border: 1px solid #ccc;
        border-radius: 8px;
    }
    .search-box input[type="submit"] {
        padding: 10px 24px;
        background: #007bff;
        border: none;
        color: #fff;
        border-radius: 8px;
        font-weight: bold;
        cursor: pointer;
    }
    .search-box input[type="submit"]:hover {
        background: #0056b3;
    }
    .btn-insert {
        margin-left: auto;
        padding: 10px 24px;
        background: #4CAF50;
        color: #fff;
        border-radius: 8px;
        border: none;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
        transition: background 0.2s;
        text-decoration: none;
        display: inline-block;
    }
    .btn-insert:hover {
        background: #45a049;
    }
    /* 이하 테이블, 페이징 등 기존 스타일 동일 ... */
    table {
        width: 100%;
        border-collapse: collapse;
        margin-bottom: 18px;
        background: #fafafa;
    }
    th, td {
        border-bottom: 1px solid #e1e1e1;
        padding: 12px 8px;
        text-align: center;
    }
    th {
        background: #f3f3f3;
        font-weight: bold;
    }
    tr:hover {
        background: #f1f8e9;
        transition: background 0.2s;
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
    
    .no-data {
        text-align: center;
        color: #888;
        font-size: 18px;
        padding: 36px 0 32px 0;
        letter-spacing: 1px;
    }
</style>

<div class="container">
    <h2>학과 목록</h2>
    <form class="search-box" action="deptList.do" method="get">
        <input type="text" name="deptName" value="${param.deptName}" placeholder="학과명으로 검색">
        <input type="submit" value="검색">
        <a href="deptInsert.do" class="btn-insert">학과 등록</a>
    </form>

    <table>
        <thead>
            <tr>
                <th>학과 코드</th>
                <th>학과명</th>
                <th>사무실 위치</th>
                <th>전화번호</th>
            </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${not empty deptList}">
                <c:forEach var="dept" items="${deptList}">
                    <tr>
                        <td>${dept.deptCode}</td>
                        <td>${dept.deptName}</td>
                        <td>${dept.deptOffice}</td>
                        <td>${dept.deptTel}</td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="4" class="no-data">등록된 학과가 없습니다.</td>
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
