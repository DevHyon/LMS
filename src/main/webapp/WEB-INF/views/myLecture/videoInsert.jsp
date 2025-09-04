<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ include file="../include/headerProfessor.jsp"%>

<style>
.container {
  max-width: 720px;
  margin: 40px auto;
  background: #fff;
  border-radius: 14px;
  box-shadow: 0 2px 14px rgba(0,0,0,0.05);
  padding: 28px;
}
.title-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 22px;
}
h2 {
  font-size: 1.4rem;
  font-weight: 700;
  color: #243150;
  margin: 0;
}

/* 버튼 */
.btn {
  display: inline-block;
  padding: 8px 14px;
  border-radius: 8px;
  font-weight: 600;
  cursor: pointer;
  text-decoration: none;
}
.btn.back {
  background: #f5f7fb;
  color: #3a4977;
  border: 1px solid #d7deea;
}
.btn.primary {
  background: #2e7be6;
  color: #fff;
  border: none;
}

.form-group {
  margin-bottom: 18px;
}
label {
  font-weight: 600;
  display: block;
  margin-bottom: 6px;
  color: #2f3e66;
}
input[type="text"], input[type="file"], input[type="number"], input[type="date"], textarea {
  width: 100%;
  border: 1px solid #d7deea;
  border-radius: 8px;
  padding: 10px 12px;
  box-sizing: border-box;
}
textarea {
  resize: vertical;
  min-height: 90px;
}

.actions {
  margin-top: 24px;
  display: flex;
  gap: 10px;
}
</style>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="container">
  <!-- 제목 + 목록으로 버튼 -->
  <div class="title-row">
    <h2>${subName} ${weekNo} 주차 동영상 강의 등록</h2>
    <a class="btn back" href="${ctx}/professor/myLectureDetail?lecId=${lecId}&userId=${userId}">← 목록으로</a>
  </div>

  <form action="${ctx}/professor/myLectureDetail/videoInsertForm" method="post" enctype="multipart/form-data">
    <!-- 강의 ID / 주차번호 hidden -->
    <input type="hidden" name="lecId" value="${param.lecId}">
    <input type="hidden" name="weekNo" value="${param.weekNo}">
    <input type="hidden" name="contentType" value="${contentType}">

    <div class="form-group">
      <label for="conTitle">제목</label>
      <input type="text" id="conTitle" name="conTitle" required>
    </div>

    <div class="form-group">
      <label for="conDescription">설명</label>
      <textarea id="conDescription" name="conDescription"></textarea>
    </div>

    <div class="form-group">
      <label for="uploadFiles">동영상 파일 업로드</label>
      <input type="file" id="uploadFiles" name="uploadFiles" multiple accept="video/*">
    </div>

    <div class="form-group">
      <label for="conDuration">재생시간 (분)</label>
      <input type="number" id="conDuration" name="conDuration" min="1" required>
    </div>

    <!-- 추가: 동영상 시작일 -->
    <div class="form-group">
      <label for="conDueStartDate">시작일</label>
      <input type="date" id="conDueStartDate" name="conDueStartDate" required>
    </div>

    <!-- 추가: 동영상 마감일 -->
    <div class="form-group">
      <label for="conDueEndDate">마감일</label>
      <input type="date" id="conDueEndDate" name="conDueEndDate" required>
    </div>

    <div class="actions">
      <button type="submit" class="btn primary">저장</button>
    </div>
  </form>
</div>
