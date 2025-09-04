<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ include file="../include/headerProfessor.jsp"%>

<style>
.manage-wrap {
	max-width: 1200px;
	margin: 36px auto;
	padding: 0 16px;
}

.page-title {
	font-size: 1.6rem;
	font-weight: 700;
	margin-bottom: 22px;
	color: #243150;
}

.filter-box {
	background: #fff;
	padding: 18px 20px;
	border: 1px solid #e0e6ef;
	border-radius: 12px;
	margin-bottom: 20px;
	display: flex;
	align-items: center;
	gap: 12px;
}

.table-box {
	background: #fff;
	padding: 20px;
	border: 1px solid #e0e6ef;
	border-radius: 12px;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
	
}

table {
	width: 100%;
	border-collapse: collapse;
	table-layout: fixed;
}

th, td {
	border: 1px solid #e6eaf0;
	padding: 6px;
	font-size: 0.87rem;
	text-align: center;
	white-space: nowrap;
}

th {
	background: #f8faff;
	font-weight: 600;
}

.progress {
	height: 14px;
	background: #4a6cf7;
	text-align: center;
	color: #fff;
	font-size: 0.75rem;
	line-height: 14px;
}

.status-present {
	color: #1c9d48;
	font-weight: 600;
}

.status-absent {
	color: #e3342f;
	font-weight: 600;
}
</style>

<div class="manage-wrap">
	<div class="page-title">학생 출석 / 진도 관리</div>

	<!-- ===== 강의 선택 ===== -->
	<div class="filter-box">
		<form action="${ctx}/professor/studentManage.do" method="get">
			<label>강의 선택:</label>
			<select name="lecId" onchange="this.form.submit()">
				<option value="" selected disabled>--- 강의를 선택하세요 ---</option>
				<c:forEach var="sub" items="${subList}">
					<option value="${sub.lecId}" <c:if test="${param.lecId == sub.lecId}">selected</c:if>>
						${sub.subName}
					</option>
				</c:forEach>
			</select>
		</form>
	</div>

	<!-- ===== 학생별 출석 및 진도율 ===== -->
	<div class="table-box">
		<table>
			<thead>
				<tr>
					<th>학번</th>
					<th>이름</th>
					<c:forEach var="week" begin="1" end="15">
						<th>${week}주차</th>
					</c:forEach>
					<th>총 진도율</th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${empty studentList}">
						<tr>
							<td colspan="17" style="text-align: center; color: #888; padding: 20px;">
								해당 강의의 학생이 없습니다.
							</td>
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="stu" items="${studentList}">
							<tr>
								<td>${stu.userId}</td>
								<td>${stu.userName}</td>

								<!-- ====== 주차별 진도율 표시 ====== -->
								<c:forEach var="week" begin="1" end="15">
									<c:set var="progressVal" value="${stu['week' += week += 'Progress']}" />
									<td>
										<c:choose>
											<c:when test="${not empty progressVal and progressVal >= 80}">
												<span class="status-present">✔</span>
											</c:when>
											<c:when test="${not empty progressVal}">
												<span class="status-absent">✖</span>
											</c:when>
											<c:otherwise>-</c:otherwise>
										</c:choose>
									</td>
								</c:forEach>

								<!-- 총 진도율 계산 -->
								<c:set var="sum" value="0" />
								<c:forEach var="week" begin="1" end="15">
								    <!-- 필드명 동적으로 생성 -->
								    <c:set var="fieldName" value="${'week' += week += 'Progress'}" />
								    <c:set var="progressVal" value="${stu[fieldName]}" />
								    
								    <c:if test="${not empty progressVal}">
								        <c:set var="sum" value="${sum + progressVal}" />
								    </c:if>
								</c:forEach>
								
								<c:set var="avg" value="${sum / 15.0}" />
								<td>
								    <div class="progress-bar">
								        <fmt:formatNumber value="${avg}" pattern="0"/>%
								    </div>
								</td>


							</tr>
						</c:forEach>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</div>
</div>
