<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ include file="../include/headerProfessor.jsp"%>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<style>
/* 등록화면과 동일 스타일 */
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

.form-group input[type="text"], .form-group textarea {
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

.file-list {
	margin-top: 10px;
}

.file-item {
	display: flex;
	align-items: center;
	gap: 8px;
	margin-bottom: 6px;
}

.file-item span {
	color: #2b3966;
}

.file-item button {
	border: none;
	background: none;
	color: #e63946;
	cursor: pointer;
	font-size: 0.9rem;
	text-decoration: underline;
}

.btn-file-delete {
	background: #ef5350;
	color: #fff;
	border: none;
	border-radius: 6px;
	padding: 2px 11px;
	font-size: 12px;
	margin-left: 10px;
	cursor: pointer;
}

.btn-file-delete:hover {
	background: #b71c1c;
}

</style>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="detail-wrap">

	<!-- 상단 영역 -->
	<div class="top-box">
		<div
			style="display: flex; justify-content: space-between; align-items: center; gap: 10px">
			<div class="page-title">공지사항 수정</div>
			<div class="actions">
				<a class="btn"
					href="${ctx}/professor/myLectureDetail/notice?lecId=${lecId}">
					← 목록으로 </a>
			</div>
		</div>
	</div>

	<!-- 수정 폼 -->
	<div class="form-box">
		<form method="post" action="${ctx}/professor/myLectureDetail/notice/noticeUpdateForm" enctype="multipart/form-data">
			<input type="hidden" name="lecId" value="${lecId}">
			<input type="hidden" name="lecNoticeNo" value="${lecNoticeNo}">
			<input type="hidden" name="userId" value="${notice.userId}">
			<input type="hidden" name="fileGroupNo" value="${notice.fileGroupNo}">

			<div class="form-group">
				<label for="lecTitle">제목</label> <input type="text" id="lecTitle"
					name="lecTitle" value="${notice.lecTitle}" required>
			</div>

			<div class="form-group">
				<label for="lecContent">내용</label>
				<textarea id="lecContent" name="lecContent">${notice.lecContent}</textarea>
			</div>

			<div class="form-group">
				<label>기존 첨부파일</label>
				<div class="file-list">
					<c:forEach var="file" items="${fileList}">
						<div class="file-item" data-file-id="${file.fileId}">
							<span>📎 ${file.fileOriginalName}</span>
							<button type="button" class="btn-file-delete" onclick="deleteFile(this, ${file.fileId}, ${fileGroupNo})">삭제</button>
						</div>
					</c:forEach>
					<c:if test="${empty notice.fileGroupNo}">
						<div style="color: #8a98b5;">첨부된 파일이 없습니다.</div>
					</c:if>
				</div>
			</div>

			<div class="form-group">
				<label for="uploadFiles">새 첨부파일 추가</label>
				<input type="file" id="uploadFiles" name="uploadFiles" multiple accept="*/*">
			</div>

			<div class="btn-row">
				<button type="submit" class="btn primary">수정 완료</button>
				<a href="${ctx}/professor/myLectureDetail/notice/noticeUpdateForm?lecId=${lecId}&lecNoticeNo=${lecNoticeNo}"
					class="btn">취소</a>
			</div>
		</form>
	</div>
</div>

<script>
function deleteFile(btn, fileId, fileGroupNo) {
    if (!confirm('이 파일을 삭제할까요?')) return;

    $.ajax({
        url: '/professor/myLectureDetail/notice/noticeUpdate/fileDelete',
        type: 'POST',
        data: {
            fileId: fileId,
            fileGroupNo: fileGroupNo
        },
        dataType: 'json',
        success: function(data) {
            if (data.success) {
                // 삭제 성공하면 DOM에서 해당 div 삭제
                var fileItem = $(btn).closest('.file-item');
                fileItem.remove();
                
                // fileGroupNo 삭제하기
                $.ajax({
					url: '/professor/myLectureDetail/notice/noticeUpdate/fileGroupNoDelete',
					type: 'POST',
					data: {
						fileId: fileId,
						fileGroupNo: fileGroupNo
					},
					dataType: 'json',
					success: function(data) {
						if(data.success) {
							alert('삭제 성공!!!');
						} else {
						alert('deleteFileGroupNo 삭제에 실패했습니다.');
						}
					},
					error:function() {
						alert('deleteFileGroupNo 삭제 요청 실패');
					}
				});
            } else {
                alert('삭제에 실패했습니다.');
            }
        },
        error: function() {
            alert('deleteFile 삭제 요청 실패');
        }
    });
}

</script>
