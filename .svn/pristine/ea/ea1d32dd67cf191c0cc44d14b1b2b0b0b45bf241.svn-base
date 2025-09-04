<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<c:choose>
    <c:when test="${role eq 'ROLE_SCHOOL'}">
        <jsp:include page="../include/headerSchool.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_STUDENT'}">
        <jsp:include page="../include/headerStudent.jsp" />
    </c:when>
</c:choose>


<style>
.container {
	max-width: 560px;
	margin: 40px auto 0 auto;
	background: #fff;
	padding: 32px 28px;
	border-radius: 14px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.10);
}

h2 {
	text-align: center;
	margin-bottom: 30px;
}

.info-row {
	margin-bottom: 18px;
	display: flex;
}

.info-label {
	width: 110px;
	font-weight: bold;
	color: #555;
	flex-shrink: 0;
}

.info-value {
	flex: 1;
	color: #232323;
	word-break: break-all;
}

.file-list {
	margin-top: 8px;
}

.file-item {
	margin-bottom: 6px;
}

.btn-wrap {
	margin-top: 34px;
	text-align: center;
}

.btn {
	padding: 9px 22px;
	border: none;
	border-radius: 8px;
	font-size: 15px;
	margin: 0 6px;
	cursor: pointer;
	transition: background 0.18s;
}

.btn-list {
	background: #757575;
	color: #fff;
}

.btn-list:hover {
	background: #424242;
}

.btn-edit {
	background: #4CAF50;
	color: #fff;
}

.btn-edit:hover {
	background: #388e3c;
}

.btn-delete {
	background: #f44336;
	color: #fff;
}

.btn-delete:hover {
	background: #b71c1c;
}

.period {
	letter-spacing: 1px;
}

.desc-area {
	min-height: 60px;
	background: #f6f7fa;
	border-radius: 8px;
	padding: 15px;
}
</style>
<div class="container">
    <h2>봉사활동 상세</h2>

    <div class="info-row">
        <div class="info-label">봉사명</div>
        <div class="info-value">${vol.volName}</div>
    </div>

    <div class="info-row">
        <div class="info-label">설명</div>
        <div class="info-value desc-area">
            <c:out value="${vol.volDescription}" />
        </div>
    </div>

    <div class="info-row">
        <div class="info-label">기간</div>
        <div class="info-value period">
            <fmt:formatDate value="${vol.volStartDate}" pattern="yyyy-MM-dd"/> ~ 
            <fmt:formatDate value="${vol.volEndDate}" pattern="yyyy-MM-dd"/>
        </div>
    </div>

    <div class="info-row">
        <div class="info-label">장소</div>
        <div class="info-value">${vol.volLocation}</div>
    </div>

    <div class="info-row">
        <div class="info-label">등록자</div>
        <div class="info-value">${vol.volRegistrant}</div>
    </div>

    <div class="info-row">
        <div class="info-label">등록일</div>
        <div class="info-value"><fmt:formatDate value="${vol.volCreatedAt}" pattern="yyyy-MM-dd"/></div>
    </div>

    <div class="info-row">
        <div class="info-label">수정일</div>
        <div class="info-value"><fmt:formatDate value="${vol.volUpdatedAt}" pattern="yyyy-MM-dd"/></div>
    </div>

    <div class="info-row">
        <div class="info-label">첨부파일</div>
        <div class="info-value file-list">
            <c:choose>
                <c:when test="${not empty fileList}">
                    <c:forEach var="file" items="${fileList}">
                        <div class="file-item">
                            <form action="downloadFile.do" method="get" style="display:inline;">
                                <input type="hidden" name="fileId" value="${file.fileId}" />
                                <input type="hidden" name="fileGroupNo" value="${fileGroupNo}" />
                                <button type="submit" class="btn" style="padding: 4px 15px; font-size: 13px; background:#ececec; color:#222;">
                                    ${file.fileOriginalName}
                                </button>
                            </form>
                        </div>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <span style="color:#888;">첨부파일 없음</span>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <div class="btn-wrap">
        <c:choose>
        	<c:when test="${role eq 'ROLE_SCHOOL'}">
	        	<button type="button" class="btn btn-list" onclick="location.href='/school/volList.do'">목록</button>
	        	<button type="button" class="btn btn-edit" onclick="location.href='/school/volUpdate.do?volId=${vol.volId}'">수정</button>
		        <button type="button" class="btn btn-delete" onclick="if(confirm('정말 삭제할까요?')) location.href='/school/volDelete.do?volId=${vol.volId}'">삭제</button>
        	</c:when>
        	<c:when test="${role eq 'ROLE_STUDENT'}">
        		<c:if test="${canApply}">
		        	<button type="button" class="btn btn-list" onclick="location.href='/student/volApply.do?volId=${vol.volId}'">신청</button>
		        </c:if>
		        <button type="button" class="btn btn-list" onclick="location.href='/student/volList.do'">목록</button>
        	</c:when>
        </c:choose>
        
    </div>
</div>
