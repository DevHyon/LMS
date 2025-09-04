<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>
<!-- /// menu.jsp 인클루드 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- /// menu.jsp 인클루드 끝 /// -->
<c:if test="${exception.message=='Access Denied'}">
	<script>location.href="/login";</script>
</c:if>

	<div class="jumbotron">
		<!-- container : 이 안에 내용있다 -->
		<div class="container">
			<h1 class="display-3">${exception.message}</h1>
		</div>
	</div>
	
	<!-- /// 관리자는 오류 상세를 볼 수 있음 시작 /// -->
<%-- 	<sec:authorize access="hasRole('ROLE_ADMIN')"> --%>
		<div class="error-content">
			<c:forEach var="stack" items="${exception.getStackTrace()}" varStatus="stat"> 
				<h5>
					<i class="fas fa-exclamation-triangle text-warning"></i>${stack.toString()}
				</h5>
			</c:forEach>
		</div>
<%-- 	</sec:authorize> --%>
	<!-- /// 관리자는 오류 상세를 볼 수 있음 끝 /// -->
	
	<!-- ----------------오류 처리 내용 시작 ----------------------- -->
	<section class="content">
		<div class="error-page">
			<div class="error-content">
				<p><img src="/images/error.jpg" /></p>
				<p><a href="/jsp/products" class="btn btn-secondary">상품 목록&raquo;</a></p>
			</div>
		</div>
	</section>
	<!-- ----------------오류 처리 내용 끝 ----------------------- -->
	
<!-- /// footer.jsp 인클루드 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- /// footer.jsp 인클루드 끝 /// -->




