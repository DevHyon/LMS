<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:choose>
	<c:when test="${canEdit}">
		<jsp:include page="../include/headerSchool.jsp" />
	</c:when>
	<c:otherwise>
		<jsp:include page="../include/headerStudent.jsp" />
	</c:otherwise>
</c:choose>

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
	margin-bottom: 12px;
	display: flex;
	justify-content: flex-end;
	gap: 8px;
}
.btn-delete {
	background: #d84315;
	color: #fff;
	padding: 8px 18px;
	border-radius: 10px;
	border: none;
	font-size: 15px;
	cursor: pointer;
	transition: background 0.2s;
}
.btn-delete:hover {
	background: #b71c1c;
}

/* 페이징 스타일 (기존 유지) */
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
.paging a:hover { background: #263238; color: #fff; }
.paging .active { background: #546e7a; color: #fff; font-weight: bold; pointer-events: none; cursor: default; }
</style>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="container">
	<h2>내가 신청한 봉사 목록</h2>

	<!-- 상단 버튼 -->
	<div class="top-bar">
		<button type="button" class="btn-delete" onclick="cancelSelected()">선택한 봉사신청 취소</button>
	</div>

	<form id="cancelForm" method="post" action="${ctx}/student/volApplyCancel">
		<table>
			<thead>
				<tr>
					<th><input type="checkbox" id="checkAll"></th>
					<th>번호</th>
					<th>봉사명</th>
					<th>신청날짜</th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${not empty volApplyList}">
						<c:forEach var="apply" items="${volApplyList}" varStatus="stat">
							<tr>
								<td>
									<input type="checkbox" name="volIds" value="${apply.volId}" class="row-check">
								</td>
								<td>${stat.count}</td>
								<td>${apply.volName}</td>
								<td class="period">
									<fmt:formatDate value="${apply.applyDate}" pattern="yyyy-MM-dd" />
								</td>
							</tr>
						</c:forEach>
					</c:when>
					<c:otherwise>
						<tr>
							<td colspan="4">신청한 봉사활동이 없습니다.</td>
						</tr>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</form>

	<!-- 페이징 처리 -->
	<div class="paging">
		<c:if test="${paging.totalPage > 1}">
			<c:if test="${paging.page > 1}">
				<a href="?page=1">&laquo;</a>
				<a href="?page=${paging.page-1}">&lt;</a>
			</c:if>
			<c:forEach var="i" begin="${paging.startPage}" end="${paging.endPage}">
				<c:choose>
					<c:when test="${i == paging.page}">
						<span class="active">${i}</span>
					</c:when>
					<c:otherwise>
						<a href="?page=${i}">${i}</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${paging.page < paging.totalPage}">
				<a href="?page=${paging.page+1}">&gt;</a>
				<a href="?page=${paging.totalPage}">&raquo;</a>
			</c:if>
		</c:if>
	</div>
</div>

<script>
// 전체 선택/해제
document.getElementById("checkAll").addEventListener("click", function() {
	const checked = this.checked;
	document.querySelectorAll(".row-check").forEach(cb => cb.checked = checked);
});

// 선택 취소
function cancelSelected() {
	const checked = document.querySelectorAll(".row-check:checked");
	if (checked.length === 0) {
		alert("취소할 봉사활동을 선택하세요.");
		return;
	}
	if (confirm("선택한 봉사신청을 취소하시겠습니까?")) {
		document.getElementById("cancelForm").submit();
	}
}
</script>
