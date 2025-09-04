<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../include/headerSchool.jsp" %>

<style>
    .container {
        max-width: 900px;
        margin: 40px auto;
        background: #fff;
        padding: 30px;
        border-radius: 14px;
        box-shadow: 0 4px 14px rgba(0,0,0,0.09);
    }
    h2 {
        text-align: center;
        margin-bottom: 30px;
    }
    .top-row {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 20px;
    }
    .search-row {
        display: flex;
        gap: 12px;
    }
    .search-row select, .search-row input[type="text"] {
        padding: 5px 10px;
        border: 1px solid #ddd;
        border-radius: 8px;
    }
    .btn-search, .btn-add {
        padding: 10px 30px;
        border: none;
        border-radius: 8px;
        font-weight: bold;
        cursor: pointer;
        transition: background 0.15s;
    }
    .btn-search {
        background-color: #4CAF50;
        color: white;
        margin-left: 8px;
    }
    .btn-search:hover {
        background: #45a049;
    }
    .btn-add {
        background-color: #2196f3;
        color: white;
    }
    .btn-add:hover {
        background: #1976d2;
    }
    table {
        width: 100%;
        border-collapse: separate;
        border-spacing: 0;
        margin-top: 12px;
        background: #fafafa;
        border-radius: 12px;
        overflow: hidden;
        box-shadow: 0 2px 10px rgba(0,0,0,0.06);
    }
    th, td {
        padding: 13px 10px;
        text-align: center;
    }
    th {
        background: #f2f2f8;
        font-weight: 700;
    }
    tr {
        border-bottom: 1px solid #f1f1f1;
    }
    tr:last-child {
        border-bottom: none;
    }
    .no-result {
        text-align: center;
        padding: 30px 0;
        color: #aaa;
    }
</style>
<div class="container">
    <h2>과목 목록</h2>

    <div class="top-row">
        <!-- 검색 폼 -->
        <form method="get" action="subList.do">
            <div class="search-row">
                <select name="deptCode">
                    <option value="">학과 전체</option>
                    <c:forEach var="dept" items="${deptList}">
                        <option value="${dept.deptCode}" <c:if test="${param.deptCode eq dept.deptCode}">selected</c:if>>
                            ${dept.deptName}
                        </option>
                    </c:forEach>
                </select>
                <select name="subType">
                    <option value="">유형 전체</option>
                    <option value="MAJOR_REQ" <c:if test="${param.subType eq 'MAJOR_REQ'}">selected</c:if>>전·필</option>
                    <option value="MAJOR_SEL" <c:if test="${param.subType eq 'MAJOR_SEL'}">selected</c:if>>전·선</option>
                    <option value="GEN_REQ" <c:if test="${param.subType eq 'GEN_REQ'}">selected</c:if>>교·필</option>
                    <option value="GEN_SEL" <c:if test="${param.subType eq 'GEN_SEL'}">selected</c:if>>교·선</option>
                </select>
                <input type="text" name="subName" value="${param.subName}" placeholder="과목명 검색">
                <button type="submit" class="btn-search">검색</button>
		        <!-- 과목 등록 버튼 -->
		        <a href="subInsert.do" class="btn-add" style="margin-left:16px;">+ 과목 등록</a>
            </div>
        </form>
    </div>

    <!-- 목록 테이블 -->
    <table>
        <thead>
            <tr>
                <th>번호</th>
                <th>학과명</th>
                <th>과목코드</th>
                <th>과목명</th>
                <th>유형</th>
                <th>학점</th>
                <th>개설학기</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${not empty subjectList}">
                    <c:forEach var="sub" items="${subjectList}" varStatus="vs">
                        <tr>
                            <td>${vs.index + 1}</td>
                            <td>${sub.deptName}</td>
                            <td>${sub.subCode}</td>
                            <td>${sub.subName}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${sub.subType eq 'MAJOR_REQ'}">전·필</c:when>
                                    <c:when test="${sub.subType eq 'MAJOR_SEL'}">전·선</c:when>
                                    <c:when test="${sub.subType eq 'GEN_REQ'}">교·필</c:when>
                                    <c:when test="${sub.subType eq 'GEN_SEL'}">교·선</c:when>
                                    <c:otherwise>-</c:otherwise>
                                </c:choose>
                            </td>
                            <td>${sub.subCredit}</td>
                            <td>${sub.semesterOffered}</td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="8" class="no-result">등록된 과목이 없습니다.</td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>
