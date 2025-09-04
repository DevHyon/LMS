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

<style>
/* ===== 기본 레이아웃 ===== */
.detail-wrap {
	max-width: 1100px;
	margin: 36px auto 0 auto;
	padding: 0 12px;
}

.top-box, .section, .side {
	background: #fff;
	border-radius: 14px;
	box-shadow: 0 2px 16px #e4eefd2f;
}

.top-box {
	padding: 22px 24px;
	margin-bottom: 18px;
	border: 1px solid #e9edf2;
}

.title-row {
	display: flex;
	align-items: center;
	justify-content: space-between;
	gap: 10px;
}

.page-title {
	font-size: 1.4rem;
	font-weight: 800;
	color: #243150;
}

.back-btn {
	border: 1px solid #d7deea;
	background: #f5f7fb;
	color: #3a4977;
	border-radius: 8px;
	padding: 8px 12px;
	cursor: pointer;
}

.grid {
	display: grid;
	grid-template-columns: 260px 1fr;
	gap: 18px;
}

.side {
	padding: 18px 16px;
	height: max-content;
	border: 1px solid #e9edf2;
}

.side-title {
	font-size: 1.05rem;
	font-weight: 700;
	margin-bottom: 8px;
	color: #2c3e66;
}

.week-list {
	list-style: none;
	padding: 0;
	margin: 0;
}

.week-item {
	display: flex;
	align-items: center;
	gap: 10px;
	padding: 9px 10px;
	border-radius: 8px;
	cursor: pointer;
	color: #425379;
}

.week-item:hover {
	background: #f7f9fd;
}

.week-item.active {
	background: #2363e6;
	color: #fff;
}

.folder-ic {
	width: 18px;
	height: 18px;
	background: #90a7ce;
	border-radius: 4px;
	position: relative;
	display: inline-block;
}

.folder-ic:before {
	content: "";
	position: absolute;
	left: 2px;
	top: -3px;
	width: 10px;
	height: 6px;
	background: #90a7ce;
	border-radius: 4px 4px 0 0;
}

.main {
	display: flex;
	flex-direction: column;
	gap: 18px;
}

/* ===== 주차 섹션 ===== */
.section {
	border: 1px solid #e9edf2;
}

.section-hd {
	padding: 16px 18px;
	border-bottom: 1px solid #e9edf2;
	display: flex;
	align-items: center;
	gap: 10px;
	cursor: pointer;
}

.section-badge {
	width: 28px;
	height: 28px;
	border-radius: 8px;
	background: #e8eff9;
	color: #2f4a72;
	display: flex;
	align-items: center;
	justify-content: center;
	font-weight: 800;
}

.section-title {
	font-size: 1.15rem;
	font-weight: 800;
	color: #243150;
	margin: 0;
	flex: 1;
}

.section-toggle {
	font-size: 20px;
}

/* ===== 섹션 본문 ===== */
.section-body {
	display: none;
	padding: 16px 18px;
}

.items {
	display: flex;
	flex-direction: column;
	gap: 14px;
}

/* ===== 카드 ===== */
.card {
	border: 1px solid #d9e4f2;
	border-radius: 12px;
	background: #fdfdff;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.card-header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 14px 16px;
	cursor: pointer;
}

.card-title {
	font-weight: 700;
	color: #2b3966;
	text-decoration: none !important;
}

a.card {
    text-decoration: none !important; /* 밑줄 제거 */
    color: inherit !important;        /* 글자색도 상속 */
}

a.card:hover {
    text-decoration: none !important; /* hover 시에도 밑줄 제거 */
}


/* 버튼 */
.btn {
	border: 1px solid #d7deea;
	background: #f5f7fb;
	border-radius: 8px;
	padding: 6px 10px;
	color: #3a4977;
	text-decoration: none;
	display: inline-block;
	cursor: pointer;
}

.btn.primary {
	background: #2e7be6;
	color: #fff;
	border-color: #2e7be6
}

/* 타일 영역 */
.tile-row {
	display: flex;
	gap: 16px;
	margin: 18px 0;
}

.tile {
	flex: 1;
	display: flex;
	align-items: center;
	gap: 12px;
	padding: 16px 20px;
	background: #fff;
	border: 1px solid #e2e8f5;
	border-radius: 14px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
	text-decoration: none;
	color: #2c3e66;
	font-weight: 600;
	transition: all 0.2s ease;
}

.tile:hover {
	background: #f7faff;
	transform: translateY(-2px);
	box-shadow: 0 4px 14px rgba(0, 0, 0, 0.08);
}

.doc-ic {
	font-size: 1.4rem;
}

.tile-text {
	font-size: 1.05rem;
}

/* 반응형 */
@media ( max-width :1024px) {
	.grid {
		grid-template-columns: 1fr;
	}
}
</style>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<div class="detail-wrap">
	<!-- 상단 -->
	<div class="top-box">
		<div class="title-row">
			<div class="page-title">
				${subName} <span
					style="font-size: .95rem; font-weight: 500; color: #6e7c95; margin-left: 6px;">
					(교수: ${professorName}, 시간표: ${schedule}) </span>
			</div>

			<!-- 버튼 묶음 (강좌 홈 → 채팅방) -->
			<div style="display:flex; flex-direction:column; gap:8px; align-items:flex-end;">
				<c:choose>
					<c:when test="${role eq 'ROLE_PROFESSOR'}">
						<a href="${ctx}/professor/main">
							<button type="button" class="back-btn">← 강좌 홈</button>
						</a>

						<c:choose>
							<c:when test="${not empty roomId}">
								<!-- roomId가 있으면 채팅방 입장 -->
								<a href="${ctx}/professor/chat/room/${roomId}">
									<button type="button" class="back-btn">💬 채팅방 입장</button>
								</a>
							</c:when>
							<c:otherwise>
								<!-- roomId가 없으면 채팅방 만들기 -->
								<a href="javascript:createChatRoom(${detail.lecId}, '${userId}')">
									<button type="button" class="back-btn">💬 채팅방 만들기</button>
								</a>
							</c:otherwise>
						</c:choose>
					</c:when>

					<c:when test="${role eq 'ROLE_STUDENT'}">
						<a href="${ctx}/student/main">
							<button type="button" class="back-btn">← 강좌 홈</button>
						</a>
						<c:if test="${tf}">
							<a href="${ctx}/student/chat/room/${roomId}">
								<button type="button" class="back-btn">💬 채팅방 입장</button>
							</a>
						</c:if>
					</c:when>
				</c:choose>
			</div>
		</div>
	</div>

	<!-- 공지사항 타일 -->
	<div class="tile-row">
		<c:choose>
			<c:when test="${role eq 'ROLE_PROFESSOR'}">
				<a class="tile"
					href="${pageContext.request.contextPath}/professor/myLectureDetail/notice?lecId=${detail.lecId}">
					<div class="doc-ic">📄</div>
					<div>강의 공지사항</div>
				</a>
			</c:when>
			<c:when test="${role eq 'ROLE_STUDENT'}">
				<a class="tile"
					href="${pageContext.request.contextPath}/student/myLectureDetail/notice?lecId=${detail.lecId}">
					<div class="doc-ic">📄</div>
					<div>강의 공지사항</div>
				</a>
			</c:when>
		</c:choose>
	</div>

	<div class="grid">
		<!-- 좌측: 주차 네비 -->
		<aside class="side">
			<div class="side-title">주차</div>
			<ul class="week-list">
				<c:forEach begin="1" end="15" var="wk">
					<li class="week-item ${wk==1 ? 'active' : ''}"
						data-target="week-${wk}"><span class="folder-ic"></span><span>${wk}주차</span>
					</li>
				</c:forEach>
			</ul>
		</aside>

		<!-- 우측: 본문 -->
		<section class="main">
			<c:forEach begin="1" end="15" var="wk">
				<div class="section" id="week-${wk}">
					<div class="section-hd" onclick="toggleSection(this)">
						<div class="section-badge">${wk}</div>
						<h3 class="section-title">${wk}주차</h3>
						<div class="section-toggle">＋</div>
					</div>

					<div class="section-body">
						<div class="items">
							<!-- 등록된 콘텐츠 출력 -->
							<c:forEach items="${weekItems}" var="it">
								<c:if test="${it.weekNo == wk}">
									<c:choose>
										<c:when test="${role eq 'ROLE_PROFESSOR'}">
											<a class="card" href="${ctx}/professor/myLectureDetail/${it.contentType}Detail?lecId=${detail.lecId}&contentId=${it.contentId}">
												<div class="card-header">
													<div class="card-title">
														<c:choose>
															<c:when test="${it.contentType == 'video'}">🎬 동영상 강의</c:when>
															<c:when test="${it.contentType == 'assignment'}">📝 과제</c:when>
															<c:otherwise>📄 자료</c:otherwise>
														</c:choose>
														- ${it.conTitle}
													</div>
												</div>
											</a>
										</c:when>
										<c:when test="${role eq 'ROLE_STUDENT'}">
											<a class="card" href="${ctx}/student/myLectureDetail/${it.contentType}Detail?lecId=${detail.lecId}&contentId=${it.contentId}">
												<div class="card-header">
													<div class="card-title">
														<c:choose>
															<c:when test="${it.contentType == 'video'}">🎬 동영상 강의</c:when>
															<c:when test="${it.contentType == 'assignment'}">📝 과제</c:when>
															<c:otherwise>📄 자료</c:otherwise>
														</c:choose>
														- ${it.conTitle}
													</div>
												</div>
											</a>
										</c:when>
									</c:choose>
								</c:if>
							</c:forEach>

							<!-- 교수 전용: 등록 버튼 (주차별 체크) -->
							<c:if test="${role eq 'ROLE_PROFESSOR'}">
								<c:set var="hasVideo" value="false" />
								<c:set var="hasAssignment" value="false" />

								<!-- 주차 콘텐츠 돌면서 체크 -->
								<c:forEach items="${weekItems}" var="chk">
									<c:if test="${chk.weekNo == wk && chk.contentType == 'video'}">
										<c:set var="hasVideo" value="true" />
									</c:if>
									<c:if test="${chk.weekNo == wk && chk.contentType == 'assignment'}">
										<c:set var="hasAssignment" value="true" />
									</c:if>
								</c:forEach>

								<div style="margin-top: 12px;">
									<c:if test="${hasVideo == false}">
										<a href="${ctx}/professor/myLectureDetail/videoInsert?lecId=${detail.lecId}&weekNo=${wk}"
											class="btn primary">+ 동영상 등록</a>
									</c:if>
									<c:if test="${hasAssignment == false}">
										<a href="${ctx}/professor/myLectureDetail/assignmentInsert?lecId=${detail.lecId}&weekNo=${wk}"
											class="btn primary">+ 과제 등록</a>
									</c:if>
								</div>
							</c:if>
							
						</div>
					</div>
				</div>
			</c:forEach>
		</section>
	</div>
</div>

<script>
// 좌측 주차 클릭 시 스크롤
document.querySelectorAll('.week-item').forEach(function(li){
  li.addEventListener('click', function(){
    document.querySelectorAll('.week-item').forEach(x=>x.classList.remove('active'));
    li.classList.add('active');
    const id = li.getAttribute('data-target');
    const target = document.getElementById(id);
    if(target){
      window.scrollTo({ top: target.offsetTop - 12, behavior: 'smooth' });
    }
  });
});

// 주차 토글
function toggleSection(header){
  const body = header.nextElementSibling;
  const toggle = header.querySelector('.section-toggle');
  if(body.style.display === "block"){
    body.style.display = "none";
    toggle.textContent = "＋";
  }else{
    body.style.display = "block";
    toggle.textContent = "－";
  }
}

function createChatRoom(lecId, userId) {
	fetch("${ctx}/professor/chat/createChatRoom", {
		method: "POST",
		headers: {"Content-Type":"application/json"},
		body: JSON.stringify({
			lecId: lecId,
			roomName: "강의 " + lecId + " 단톡방",
			userId: userId,
			participants: []
		})
	})
	.then(res => res.json())
	.then(data => {
		alert("채팅방 생성 완료!");
		location.href = "${ctx}/professor/chat/room/" + data.roomId;		// chatRoom.jsp 입장
	})
}
</script>
