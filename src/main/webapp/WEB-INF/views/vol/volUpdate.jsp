<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%@ include file="../include/headerSchool.jsp"%>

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

.form-row {
	margin-bottom: 18px;
	display: flex;
}

.form-label {
	width: 110px;
	font-weight: bold;
	color: #555;
	flex-shrink: 0;
}

.form-input {
	flex: 1;
}

input[type="text"], textarea, input[type="date"] {
	width: 100%;
	font-size: 15px;
	border-radius: 7px;
	border: 1px solid #d1d5db;
	padding: 8px;
	box-sizing: border-box;
	background: #f6f7fa;
}

textarea {
	min-height: 60px;
	resize: vertical;
}

.file-list {
	margin-top: 8px;
}

.file-item {
	margin-bottom: 6px;
	display: flex;
	align-items: center;
}

.file-name {
	flex: 1;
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

.btn-save {
	background: #1976d2;
	color: #fff;
}

.btn-save:hover {
	background: #0d47a1;
}
</style>
<script>
function deleteFile(btn, fileId, fileGroupNo) {
    if (!confirm('이 파일을 삭제할까요?')) return;

    $.ajax({
        url: 'deleteFile',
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
					url: 'deleteFileGroupNo',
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

</head>
<body>
	<div class="container">
		<h2>봉사활동 수정</h2>
		<form action="volUpdateForm.do" method="post" enctype="multipart/form-data" autocomplete="off">
			<input type="hidden" name="volId" value="${vol.volId}" />
			<input type="hidden" name="volRegistrant" value="${userId}" />
			<input type="hidden" name="volFileGroupNo" value="${vol.volFileGroupNo}" />

			<div class="form-row">
				<div class="form-label">봉사명</div>
				<div class="form-input">
					<input type="text" name="volName" required value="${vol.volName}" />
				</div>
			</div>

			<div class="form-row">
				<div class="form-label">설명</div>
				<div class="form-input">
					<textarea name="volDescription" required>${vol.volDescription}</textarea>
				</div>
			</div>

			<div class="form-row">
				<div class="form-label">기간</div>
				<div class="form-input" style="display: flex; gap: 10px;">
					<input type="date" name="volStartDate" required
						value="<fmt:formatDate value='${vol.volStartDate}' pattern='yyyy-MM-dd'/>" />
					<span style="margin: 0 6px;">~</span> <input type="date"
						name="volEndDate" required
						value="<fmt:formatDate value='${vol.volEndDate}' pattern='yyyy-MM-dd'/>" />
				</div>
			</div>

			<div class="form-row">
				<div class="form-label">장소</div>
				<div class="form-input">
					<input type="text" name="volLocation" required
						value="${vol.volLocation}" />
				</div>
			</div>

			<div class="form-row">
				<div class="form-label">첨부파일</div>
				<div class="form-input file-list">
					<!-- 기존 파일 리스트 -->
					<c:choose>
						<c:when test="${not empty fileList}">
							<c:forEach var="file" items="${fileList}">
								<div class="file-item" data-file-id="${file.fileId}">
									<span class="file-name">${file.fileOriginalName}</span>
									<button type="button" class="btn-file-delete" onclick="deleteFile(this, ${file.fileId}, ${fileGroupNo})">삭제</button>
								</div>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<span style="color: #888;">첨부파일 없음</span>
						</c:otherwise>
					</c:choose>
					<div style="margin-top: 14px;">
						<input type="file" name="uploadFiles" multiple /> <span style="color: #888; font-size: 13px;">(여러 파일 선택 가능)</span>
					</div>
				</div>
			</div>

			<div class="btn-wrap">
				<button type="button" class="btn btn-list" onclick="location.href='volList.do'">목록</button>
				<button type="submit" class="btn btn-save">저장</button>
			</div>
		</form>
	</div>
