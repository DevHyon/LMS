<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:choose>
    <c:when test="${role eq 'ROLE_PROFESSOR'}">
        <jsp:include page="../include/headerProfessor.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_STUDENT'}">
        <jsp:include page="../include/headerStudent.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_SCHOOL'}">
        <jsp:include page="../include/headerSchool.jsp" />
    </c:when>
</c:choose>


<style>
    .mypage-container {
        max-width: 800px;
        margin: 40px auto;
        background: #fff;
        padding: 28px;
        border-radius: 14px;
        box-shadow: 0 4px 12px rgba(0,0,0,0.08);
    }
    h2 {
        text-align: center;
        margin-bottom: 20px;
    }
    .profile-section {
        text-align: center;
        margin-bottom: 30px;
    }
    .profile-img {
        width: 120px;
        height: 120px;
        border-radius: 50%;
        object-fit: cover;
        border: 2px solid #e5e7eb;
    }
    .form-group {
        margin-bottom: 18px;
    }
    label {
        display: block;
        font-weight: bold;
        margin-bottom: 6px;
    }
    input[type="file"], input[type="password"] {
        width: 100%;
        padding: 8px;
        border: 1px solid #ddd;
        border-radius: 6px;
    }
    .btn {
        padding: 10px 16px;
        border-radius: 8px;
        border: none;
        cursor: pointer;
        margin-right: 8px;
    }
    .btn-primary {
        background: #3382f5;
        color: #fff;
    }
    .btn-secondary {
        background: #e5e7eb;
        color: #333;
    }

    /* 모달 기본 스타일 */
    .modal {
        display: none;
        position: fixed;
        z-index: 9999;
        left: 0; top: 0;
        width: 100%; height: 100%;
        background: rgba(0,0,0,0.5);
    }
    .modal-content {
        background: #fff;
        width: 400px;
        margin: 10% auto;
        padding: 24px;
        border-radius: 12px;
        box-shadow: 0 4px 14px rgba(0,0,0,0.2);
    }
    .modal-header {
        font-weight: bold;
        font-size: 1.2rem;
        margin-bottom: 16px;
    }
    .modal-footer {
        text-align: right;
        margin-top: 16px;
    }
</style>

<div class="mypage-container">
    <h2>마이페이지</h2>
    
    <c:if test="${not empty msg}">
	    <div id="msgBox"
	         style="padding: 10px; background: #f0f4ff; border: 1px solid #3382f5; 
	                color: #234087; margin-bottom: 20px; border-radius: 6px;">
	        ${msg}
	    </div>
	</c:if>


    <!-- 프로필 이미지 섹션 -->
	<div class="profile-section">
	    <c:choose>
		    <c:when test="${role eq 'ROLE_PROFESSOR'}">
		        <c:choose>
	                <c:when test="${not empty profileFile}">
	                    <img class="profile-img"
	                         src="${pageContext.request.contextPath}/professor/profileImage?fileGroupNo=${profileFile.fileGroupNo}"
	                         alt="교수 프로필 이미지">
	                </c:when>
	                <c:otherwise>
	                    <img class="profile-img"
	                         src="${pageContext.request.contextPath}/images/default-profile.png"
	                         alt="기본 프로필">
	                </c:otherwise>
	            </c:choose>
	            <p style="margin-top:10px; font-weight:bold;">${userName}</p>
		    </c:when>
		    
		    <c:when test="${role eq 'ROLE_STUDENT'}">
		        <c:choose>
	                <c:when test="${not empty profileFile}">
	                    <img class="profile-img"
	                         src="${pageContext.request.contextPath}/student/profileImage?fileGroupNo=${profileFile.fileGroupNo}"
	                         alt="교수 프로필 이미지">
	                </c:when>
	                <c:otherwise>
	                    <img class="profile-img"
	                         src="${pageContext.request.contextPath}/images/default-profile.png"
	                         alt="기본 프로필">
	                </c:otherwise>
	            </c:choose>
	            <p style="margin-top:10px; font-weight:bold;">${userName}</p>
		    </c:when>
		    
		    <c:when test="${role eq 'ROLE_SCHOOL'}">
		        <c:choose>
	                <c:when test="${not empty profileFile}">
	                    <img class="profile-img"
	                         src="${pageContext.request.contextPath}/school/profileImage?fileGroupNo=${profileFile.fileGroupNo}"
	                         alt="교수 프로필 이미지">
	                </c:when>
	                <c:otherwise>
	                    <img class="profile-img"
	                         src="${pageContext.request.contextPath}/images/default-profile.png"
	                         alt="기본 프로필">
	                </c:otherwise>
	            </c:choose>
	            <p style="margin-top:10px; font-weight:bold;">${userName}</p>
		    </c:when>
		</c:choose>
	</div>


    <!-- 이미지 업로드 -->
    <c:choose>
    
        <c:when test="${role eq 'ROLE_PROFESSOR'}">
            <form action="/professor/mypage/updateProfileImage" method="post" enctype="multipart/form-data">
                <input type="hidden" name="userId" value="${userId}">
                <div class="form-group">
                    <label for="uploadFiles">프로필 이미지 변경</label>
                    <input type="file" name="uploadFiles" id="uploadFiles" multiple accept="image/*">
                </div>
                <button type="submit" class="btn btn-primary">이미지 변경</button>
            </form>
        </c:when>
        
        <c:when test="${role eq 'ROLE_STUDENT'}">
            <form action="/student/mypage/updateProfileImage" method="post" enctype="multipart/form-data">
                <input type="hidden" name="userId" value="${userId}">
                <div class="form-group">
                    <label for="uploadFiles">프로필 이미지 변경</label>
                    <input type="file" name="uploadFiles" id="uploadFiles" multiple accept="image/*">
                </div>
                <button type="submit" class="btn btn-primary">이미지 변경</button>
            </form>
        </c:when>
        
        <c:when test="${role eq 'ROLE_SCHOOL'}">
            <form action="/school/mypage/updateProfileImage" method="post" enctype="multipart/form-data">
                <input type="hidden" name="userId" value="${userId}">
                <div class="form-group">
                    <label for="uploadFiles">프로필 이미지 변경</label>
                    <input type="file" name="uploadFiles" id="uploadFiles" multiple accept="image/*">
                </div>
                <button type="submit" class="btn btn-primary">이미지 변경</button>
            </form>
        </c:when>
    </c:choose>

    <hr style="margin: 30px 0;">

    <!-- 비밀번호 변경 버튼 -->
    <button id="openPwModal" class="btn btn-primary">비밀번호 변경</button>
</div>

<!-- 모달 -->
<div id="pwModal" class="modal">
    <div class="modal-content">
        <div class="modal-header">비밀번호 변경</div>

        <c:choose>
        	
            <c:when test="${role eq 'ROLE_PROFESSOR'}">
                <form id="pwForm" action="${pageContext.request.contextPath}/professor/mypage/updatePassword" method="post">
                    <input type="hidden" name="userId" value="${userId}">
                    
                    <!-- step1: 현재 비밀번호 -->
                    <div id="step1">
                        <div class="form-group">
                            <label for="currentPw">현재 비밀번호</label>
                            <input type="password" name="currentPw" id="currentPw" required>
                        </div>
                        <div class="modal-footer">
                            <button type="button" id="cancelModal" class="btn btn-secondary">취소</button>
                            <button type="button" id="nextStep" class="btn btn-primary">확인</button>
                        </div>
                    </div>
        
                    <!-- step2: 새 비밀번호 -->
                    <div id="step2" style="display:none;">
                        <div class="form-group">
                            <label for="newPw">새 비밀번호</label>
                            <input type="password" name="newPw" id="newPw" required>
                        </div>
                        <div class="form-group">
                            <label for="confirmPw">새 비밀번호 확인</label>
                            <input type="password" name="confirmPw" id="confirmPw" required>
                        </div>
                        <div class="modal-footer">
                            <button type="button" id="cancelModal2" class="btn btn-secondary">취소</button>
                            <button type="submit" class="btn btn-primary">변경하기</button>
                        </div>
                    </div>
                </form>
            </c:when>

            <c:when test="${role eq 'ROLE_STUDENT'}">
                <form id="pwForm" action="${pageContext.request.contextPath}/student/mypage/updatePassword" method="post">
                    <input type="hidden" name="userId" value="${userId}">
                    
                    <!-- step1: 현재 비밀번호 -->
                    <div id="step1">
                        <div class="form-group">
                            <label for="currentPw">현재 비밀번호</label>
                            <input type="password" name="currentPw" id="currentPw" required>
                        </div>
                        <div class="modal-footer">
                            <button type="button" id="cancelModal" class="btn btn-secondary">취소</button>
                            <button type="button" id="nextStep" class="btn btn-primary">확인</button>
                        </div>
                    </div>
        
                    <!-- step2: 새 비밀번호 -->
                    <div id="step2" style="display:none;">
                        <div class="form-group">
                            <label for="newPw">새 비밀번호</label>
                            <input type="password" name="newPw" id="newPw" required>
                        </div>
                        <div class="form-group">
                            <label for="confirmPw">새 비밀번호 확인</label>
                            <input type="password" name="confirmPw" id="confirmPw" required>
                        </div>
                        <div class="modal-footer">
                            <button type="button" id="cancelModal2" class="btn btn-secondary">취소</button>
                            <button type="submit" class="btn btn-primary">변경하기</button>
                        </div>
                    </div>
                </form>
            </c:when>
            
            <c:when test="${role eq 'ROLE_SCHOOL'}">
                <form id="pwForm" action="${pageContext.request.contextPath}/school/mypage/updatePassword" method="post">
                    <input type="hidden" name="userId" value="${userId}">
                    
                    <!-- step1: 현재 비밀번호 -->
                    <div id="step1">
                        <div class="form-group">
                            <label for="currentPw">현재 비밀번호</label>
                            <input type="password" name="currentPw" id="currentPw" required>
                        </div>
                        <div class="modal-footer">
                            <button type="button" id="cancelModal" class="btn btn-secondary">취소</button>
                            <button type="button" id="nextStep" class="btn btn-primary">확인</button>
                        </div>
                    </div>
        
                    <!-- step2: 새 비밀번호 -->
                    <div id="step2" style="display:none;">
                        <div class="form-group">
                            <label for="newPw">새 비밀번호</label>
                            <input type="password" name="newPw" id="newPw" required>
                        </div>
                        <div class="form-group">
                            <label for="confirmPw">새 비밀번호 확인</label>
                            <input type="password" name="confirmPw" id="confirmPw" required>
                        </div>
                        <div class="modal-footer">
                            <button type="button" id="cancelModal2" class="btn btn-secondary">취소</button>
                            <button type="submit" class="btn btn-primary">변경하기</button>
                        </div>
                    </div>
                </form>
            </c:when>
            
        </c:choose>
    </div>
</div>


<c:choose>
    <c:when test="${role eq 'ROLE_PROFESSOR'}">
        <c:set var="checkPwUrl" value="${pageContext.request.contextPath}/professor/mypage/checkPassword"/>
    </c:when>
    
    <c:when test="${role eq 'ROLE_STUDENT'}">
        <c:set var="checkPwUrl" value="${pageContext.request.contextPath}/student/mypage/checkPassword"/>
    </c:when>
    
    <c:when test="${role eq 'ROLE_SCHOOL'}">
        <c:set var="checkPwUrl" value="${pageContext.request.contextPath}/school/mypage/checkPassword"/>
    </c:when>
</c:choose>

<script>
    // 버튼 DOM 요소 가져오기
    const openPwModal = document.getElementById("openPwModal");
    const pwModal = document.getElementById("pwModal");
    const cancelModal = document.getElementById("cancelModal");
    const cancelModal2 = document.getElementById("cancelModal2");
    const nextStepBtn = document.getElementById("nextStep"); // ✅ 여기서 정의
    const step1 = document.getElementById("step1");
    const step2 = document.getElementById("step2");

    // 모달 열기
    openPwModal.onclick = () => {
        pwModal.style.display = "block";
    };

    // 모달 닫기
    cancelModal.onclick = () => {
        pwModal.style.display = "none";
        step1.style.display = "block";
        step2.style.display = "none";
    };
    cancelModal2.onclick = () => {
        pwModal.style.display = "none";
        step1.style.display = "block";
        step2.style.display = "none";
    };

    // step1 → step2 넘어가기
    nextStepBtn.onclick = () => {
        const currentPw = document.getElementById("currentPw").value.trim();
        if (currentPw === "") {
            alert("현재 비밀번호를 입력해주세요.");
            return;
        }

        fetch("${checkPwUrl}", {
            method: "POST",
            headers: {"Content-Type": "application/x-www-form-urlencoded"},
            body: "currentPw=" + encodeURIComponent(currentPw)
        })
        .then(res => res.json())
        .then(data => {
            if (data.success) {
                step1.style.display = "none";
                step2.style.display = "block";
            } else {
                alert("현재 비밀번호가 올바르지 않습니다.");
            }
        })
        .catch(err => {
            console.error(err);
            alert("서버 오류가 발생했습니다.");
        });
    };
    
 	// 메시지 자동 제거
    window.addEventListener("DOMContentLoaded", () => {
        const msgBox = document.getElementById("msgBox");
        if (msgBox) {
            setTimeout(() => {
                msgBox.style.transition = "opacity 0.5s";
                msgBox.style.opacity = "0";
                setTimeout(() => msgBox.remove(), 300); // 페이드아웃 후 완전히 삭제
            }, 3000); // 3초 후 실행
        }
    });
</script>




