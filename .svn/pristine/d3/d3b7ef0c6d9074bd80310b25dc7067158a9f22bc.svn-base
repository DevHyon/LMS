<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:choose>
    <c:when test="${role eq 'ROLE_PROFESSOR'}">
        <jsp:include page="../include/headerProfessor.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_STUDENT'}">
        <jsp:include page="../include/headerStudent.jsp" />
    </c:when>
</c:choose>

<script src="https://cdn.jsdelivr.net/npm/sockjs-client@1/dist/sockjs.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/stompjs@2.3.3/lib/stomp.min.js"></script>

<style>
.detail-wrap {
	max-width: 900px;
	margin: 36px auto 0 auto;
	padding: 0 12px;
}

.top-box {
	background: #fff;
	border: 1px solid #e9edf2;
	border-radius: 14px;
	box-shadow: 0 2px 16px #e4eefd2f;
	padding: 22px 24px;
	margin-bottom: 18px;
}

.page-title {
	font-size: 1.4rem;
	font-weight: 800;
	color: #243150;
}

.meta {
	font-size: 0.95rem;
	color: #6e7c95;
	margin-top: 8px;
}

.section {
	background: #fff;
	border: 1px solid #e9edf2;
	border-radius: 14px;
	box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
	margin-bottom: 20px;
	padding: 20px;
}

.section-title {
	font-size: 1.2rem;
	font-weight: 700;
	color: #243150;
	margin-bottom: 14px;
}

.video-box {
	width: 100%;
	aspect-ratio: 16/9;
	background: #000;
	border-radius: 12px;
	overflow: hidden;
	margin-bottom: 20px;
}

.video-box video {
	width: 100%;
	height: 100%;
	display: block;
}

.desc {
	font-size: 1rem;
	line-height: 1.5;
	color: #444;
	margin-top: 10px;
}

.btn-back {
  border: 1px solid #d7deea;
  background: #f5f7fb;
  border-radius: 8px;
  padding: 8px 12px;
  color: #3a4977;
  text-decoration: none;
  font-weight: 600;
}

</style>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="detail-wrap">
	<!-- 상단 -->
	<div class="top-box">
		<div style="display: flex; justify-content: space-between; align-items: center;">
			<div>
				<div class="page-title">${video.conTitle}</div>
				<div class="meta">
					${video.weekNo}주차 · 교수: ${video.lecProfessorName} <br> 업로드일:
					<fmt:formatDate value="${video.conCreatedAt}" pattern="yyyy-MM-dd HH:mm" />
				</div>
				<div class="desc">
					출석 인정기간 : <fmt:formatDate value="${video.conDueStartDate}" pattern="yyyy-MM-dd" />
					 ~ <fmt:formatDate value="${video.conDueEndDate}" pattern="yyyy-MM-dd" />
					<span id="progressRate" style="margin-left:20px; font-weight:600; color:#234087;">
				        진도율 : ${proProgress != null ? proProgress : 0}%
				    </span>
				</div>
				<div id="noticeArea" style="color:green; font-weight:bold;"></div>
			</div>
			
			<!-- 오른쪽 상단 버튼 -->
			<c:choose>
				<c:when test="${role eq 'ROLE_PROFESSOR'}">
					<a class="btn-back" href="${ctx}/professor/myLectureDetail?lecId=${video.lecId}&userId=${userId}">
						← 목록으로 </a>
				</c:when>
				<c:when test="${role eq 'ROLE_STUDENT'}">
					<a class="btn-back"
						href="${ctx}/student/myLectureDetail?lecId=${video.lecId}&userId=${userId}">
						← 목록으로 </a>
				</c:when>
			</c:choose>
			
		</div>
	</div>


	<!-- 동영상 플레이어 -->
	<div class="section">
		<div class="section-title">동영상 강의</div>
		<div class="video-box">
			<video id="lectureVideo" controls>
				<source src="${ctx}${videoUrl}" type="video/mp4">
				지원하지 않는 브라우저입니다.
			</video>
		</div>
	</div>
	
	

</div>
<script>
	const video = document.getElementById("lectureVideo");
	var socket = new SockJS("${ctx}/ws");
    var stompClient = Stomp.over(socket);

    stompClient.connect({}, function(frame) {
// 		alert("WebSocket 연결됨!");
        console.log("WebSocket 연결됨: " + frame);

        // 강의별 출석 알림 구독
        var userId = ${userId};
        stompClient.subscribe("/topic/attendance/" + userId, function(message) {
            document.getElementById("noticeArea").innerText = message.body;
        });
    });
	
	// 주기적으로 서버에 진도율 저장
	video.addEventListener("timeupdate", function() {
		const progress = (video.currentTime / video.duration) * 100;
		
		// 예: 10초마다 서버에 저장
		if (Math.floor(video.currentTime) % 10 === 0) {
		  saveProgress(progress);
		}
	});
	
	// 영상 끝까지 다 보면 100% 처리
	video.addEventListener("ended", function() {
		saveProgress(100);
	});
	
	function saveProgress(progress) {
		fetch("${ctx}/student/progress/save", {
			method: "POST",
			headers: { "Content-Type": "application/json" },
			body: JSON.stringify({
				contentId: "${video.contentId}",
				proProgress: Math.round(progress)   // 정수로 저장
			})
		})
		.then(res => {
			if (res.ok) {
				const rounded = Math.round(progress);
				document.getElementById("progressRate").innerText = "진도율 : " + rounded + "%";
				
    			// 80% 이상 출석체크
    			if(rounded >= 80) checkAttendance();
			}
		});
	}
	
	function checkAttendance() {
		
		const now = new Date();
		const startDate = new Date("${video.conDueStartDate}");
	    const endDate = new Date("${video.conDueEndDate}");
	    
	    // 출석 인정기간 체크
	    if(now < startDate || now > endDate) {
			alert("출석 인정기간이 아닙니다.");
			return;
	    }
		
		fetch("${ctx}/student/attendance/check", {
			method: "POST",
			headers: { "Content-Type": "application/json" },
			body: JSON.stringify({
				lecId: "${video.lecId}",       // 강의 ID
				contentId: "${video.contentId}" // 컨텐츠 ID
			})
		})
		.then(res => res.json())
		.then(data => {
			if (data.success) {
				alert("출석이 체크되었습니다");
			} else {
				alert(data.message || "출석 체크 실패");
			}
		})
		.catch(err => {
			console.error("출석 체크 오류:", err);
		});
	}
</script>