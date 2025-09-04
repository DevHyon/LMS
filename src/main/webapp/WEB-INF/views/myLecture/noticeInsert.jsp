<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ include file="../include/headerProfessor.jsp"%>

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

.form-box {
	background: #fff;
	border: 1px solid #e9edf2;
	border-radius: 14px;
	box-shadow: 0 2px 16px #e4eefd2f;
	padding: 22px;
}

.form-group {
	margin-bottom: 18px;
}

.form-group label {
	display: block;
	font-weight: 600;
	margin-bottom: 6px;
	color: #2b3966;
}

.form-group input[type="text"],
.form-group textarea {
	width: 100%;
	padding: 10px;
	border: 1px solid #dfe6f1;
	border-radius: 8px;
	box-sizing: border-box;
}

.form-group textarea {
	min-height: 200px;
	resize: vertical;
}

.form-group input[type="file"] {
	border: none;
}

.btn-row {
	display: flex;
	gap: 10px;
	margin-top: 20px;
}
</style>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="detail-wrap">

	<!-- 상단 영역 -->
	<div class="top-box">
		<div style="display: flex; justify-content: space-between; align-items: center; gap: 10px">
			<div class="page-title">공지사항 등록</div>
			<div class="actions">
				<a class="btn" href="${ctx}/professor/myLectureDetail/notice?lecId=${lecId}">
					← 목록으로
				</a>
			</div>
		</div>
	</div>

	<!-- 입력 폼 -->
	<div class="form-box">
		<form method="post" action="${ctx}/professor/myLectureDetail/notice/noticeInsertForm" enctype="multipart/form-data">
			<input type="hidden" name="lecId" value="${lecId}">
			<input type="hidden" name="userId" value="${userId}">

			<div class="form-group">
				<label for="lecTitle">제목</label>
				<input type="text" id="lecTitle" name="lecTitle" placeholder="제목" required>
			</div>

			<div class="form-group">
				<label for="lecContent">내용</label>
				<textarea id="lecContent" name="lecContent" placeholder="내용"></textarea>
			</div>

			<div class="form-group">
				<label for="uploadFiles">첨부파일</label>
				<input type="file" id="uploadFiles" name="uploadFiles" multiple accept="*/*">
			</div>

			<div class="btn-row">
				<button type="submit" class="btn primary">등록</button>
				<a href="${ctx}/professor/myLectureDetail/notice?lecId=${lecId}" class="btn">취소</a>
			</div>
		</form>
	</div>
</div>
