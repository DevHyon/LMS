<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!-- /// menu.jsp 인클루드 시작 /// -->
<%@ include file="../include/headerStudent.jsp"%>
<!-- /// menu.jsp 인클루드 끝 /// -->

<link href="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.11/index.global.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.11/index.global.min.js"></script>
<style>
.main-wrap {
	max-width: 1000px;
	margin: 40px auto 0 auto;
	padding: 0 12px;
}

.box {
	background: #fff;
	border-radius: 14px;
	box-shadow: 0 2px 16px #e4eefd2f;
	padding: 35px 32px 38px 32px;
	margin-bottom: 32px;
}

.section-title {
	font-size: 1.2rem;
	font-weight: 700;
	color: #243150;
	margin-bottom: 26px;
	margin-top: 0;
}

.tabs {
	display: flex;
	border-bottom: 1px solid #e1e6ed;
	margin-bottom: 0.5rem;
	gap: 2px;
}

.tab-btn {
	background: #f7fafd;
	border: none;
	padding: 10px 28px;
	font-size: 1.05rem;
	color: #5c6481;
	border-radius: 10px 10px 0 0;
	cursor: pointer;
	font-weight: 500;
	margin-bottom: -1px;
	border-bottom: 2.5px solid transparent;
	transition: background 0.1s, color 0.1s;
}

.tab-btn.active {
	background: #fff;
	color: #2363e6;
	border-bottom: 2.5px solid #2363e6;
	font-weight: 700;
}

.subtabs {
	margin: 19px 0 13px 0;
	display: flex;
	gap: 7px;
}

.subtab-btn {
	border: 1px solid #e5e8ef;
	background: #f5f7fa;
	color: #6c7899;
	padding: 6px 21px;
	font-size: 1rem;
	border-radius: 7px;
	font-weight: 500;
	cursor: pointer;
	transition: background 0.12s, color 0.11s;
	text-decoration: none;   /* 👈 밑줄 제거 */
    display: inline-block;   /* 버튼처럼 보이도록 */
}

.subtab-btn:hover {
    text-decoration: none;   /* hover 시에도 밑줄 안생김 */
    background: #eaf1ff;     /* 필요하다면 hover 배경 */
}

.subtab-btn.active {
	background: #2363e6;
	color: #fff;
	border: 1px solid #2363e6;
	text-decoration: none;   /* active 상태에서도 밑줄 제거 */
}

.course-grid {
	display: grid;
	grid-template-columns: 1fr 1fr;
	gap: 18px 16px;
	margin: 18px 0 30px 0;
}

.course-card {
	background: #f8fafc;
	border-radius: 12px;
	border: 1.2px solid #e9edf2;
	box-shadow: 0 1px 8px #e3eefe19;
	padding: 18px 18px 19px 18px;
	display: flex;
	flex-direction: column;
	align-items: flex-start;
	transition: box-shadow 0.13s;
	min-height: 170px;
}

.course-card:hover {
	box-shadow: 0 2px 14px #a9bffb30;
}

.course-card-link {
    text-decoration: none;  /* 밑줄 제거 */
    color: inherit;         /* 글자 색상 상속 */
    display: block;         /* 블록으로 해서 카드 전체 클릭 가능 */
}

.course-card-link:hover {
    text-decoration: none;  /* hover 시에도 밑줄 안생기게 */
    color: #2363e6;         /* 필요하다면 hover 시 글자 색상만 변경 */
}


.course-title {
	font-size: 1.08rem;
	font-weight: 600;
	margin: 0 0 10px 0;
	color: #3a4977;
	border-bottom: 1px dashed #dde5ef;
	width: 100%;
	padding-bottom: 9px;
}

.course-thumb {
	width: 120px;
	height: 110px;
	background: #dbe2eb;
	border-radius: 9px;
	display: flex;
	align-items: center;
	justify-content: center;
	margin-top: 10px;
}

.course-thumb img {
	width: 90px;
	height: 90px;
	object-fit: contain;
}

.no-courses {
	color: #8a98b5;
	font-size: 1.04rem;
	margin-top: 30px;
	text-align: center;
	grid-column: 1/3;
}

/* 페이징 처리 시작 */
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
	box-shadow: 0 1px 2px rgba(0, 0, 0, 0.03);
	border: none;
	cursor: pointer;
}

.paging a:hover {
	background: #263238;
	color: #fff;
}

.paging .active {
	background: #546e7a;
	color: #fff;
	font-weight: bold;
	pointer-events: none;
	cursor: default;
}
/* 페이징 처리 끝 */

/* ---- 달력 ---- */
.calendar-wrap {
	background: #fff;
	border-radius: 14px;
	box-shadow: 0 2px 16px #e4eefd2f;
	padding: 32px 30px 28px 30px;
}

.calendar-header {
	display: flex;
	align-items: center;
	justify-content: space-between;
	margin-bottom: 9px;
}

.calendar-header button {
	background: #f5f7fb;
	border: 1px solid #c9d6e7;
	border-radius: 7px;
	width: 28px;
	height: 28px;
	color: #7987a9;
	font-size: 1.2rem;
	cursor: pointer;
	transition: background 0.09s;
}

.calendar-header button:hover {
	background: #dbe8ff;
}

.calendar-title {
	font-size: 1.08rem;
	font-weight: 700;
	color: #283d62;
}

.calendar-table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 7px;
}

.calendar-table th, .calendar-table td {
	border: 1px solid #e7eaf0;
	padding: 7px 0;
	text-align: center;
	font-size: 1.02rem;
	background: #fff;
}

.calendar-table th {
	background: #f3f7fb;
	color: #6c7899;
	font-weight: 500;
}

.calendar-table td {
	color: #313e59;
	height: 38px;
}
</style>
	<div class="main-wrap">

		<!-- 수강현황 박스 -->
		<div class="box">
			<div class="section-title">나의 수강현황</div>
			<!-- 탭 -->
			<div class="tabs">
				<button class="tab-btn active" id="tabCourseBtn">강좌</button>
			</div>
			<!-- 서브탭 -->
			<div class="subtabs" id="subtabArea">
				<a
					class="subtab-btn ${param.enrStatus == 'TASKING' || empty param.enrStatus ? 'active' : ''}"
					href="?enrStatus=TASKING">진행</a> <a
					class="subtab-btn ${param.enrStatus == 'COMPLETED' ? 'active' : ''}"
					href="?enrStatus=COMPLETED">대기</a> <a
					class="subtab-btn ${param.enrStatus == 'DONE' ? 'active' : ''}"
					href="?enrStatus=DONE">종료</a>
			</div>

			<!-- 강좌 카드 2열 그리드 -->
			<div class="course-grid" id="courseGrid">
				<!-- JSP 데이터 바인딩 -->
				<c:forEach var="course" items="${courseList}">
					<c:url var="detailUrl" value="/student/myLectureDetail">
						<c:param name="lecId" value="${course.lecId}" />
						<c:param name="userId" value="${course.enrUserId}" />
					</c:url>
					<a class="course-card-link" href="${detailUrl}">
						<div class="course-card" data-status="${course.enrStatus}">
							<div class="course-title">
								<c:out value="${course.subName}" />
							</div>
							<div class="course-thumb">
								<img src="/images/university.png" alt="썸네일" />
							</div>
						</div>
					</a>
				</c:forEach>
				<c:if test="${empty courseList}">
					<div class="no-courses">현재 수강 중인 강좌가 없습니다.</div>
				</c:if>
			</div>
			<!-- 페이징 처리 -->
			<div class="paging">
				<c:if test="${paging.totalCount > 0}">
					<c:set var="qs" value="&enrStatus=${enrStatus}" />
					<!-- 처음/이전 -->
					<c:choose>
						<c:when test="${paging.page == 1}">
							<span class="disabled">&laquo;</span>
							<span class="disabled">&lt;</span>
						</c:when>
						<c:otherwise>
							<a href="?page=1${qs}">&laquo;</a>
							<a href="?page=${paging.page-1}${qs}">&lt;</a>
						</c:otherwise>
					</c:choose>

					<!-- 숫자 -->
					<c:forEach var="i" begin="${paging.startPage}"
						end="${paging.endPage}">
						<c:choose>
							<c:when test="${i == paging.page}">
								<span class="active">${i}</span>
							</c:when>
							<c:otherwise>
								<a href="?page=${i}${qs}">${i}</a>
							</c:otherwise>
						</c:choose>
					</c:forEach>

					<!-- 다음/마지막 -->
					<c:choose>
						<c:when test="${paging.page == paging.totalPage}">
							<span class="disabled">&gt;</span>
							<span class="disabled">&raquo;</span>
						</c:when>
						<c:otherwise>
							<a href="?page=${paging.page+1}${qs}">&gt;</a>
							<a href="?page=${paging.totalPage}${qs}">&raquo;</a>
						</c:otherwise>
					</c:choose>
				</c:if>
			</div>

			<!-- 페이징 처리 끝 -->

		</div>

		<!-- 달력 박스 -->
		<div class="calendar-wrap">
			<div id="fullcalendar"></div>
		</div>
	</div>

	<script>
	document.addEventListener('DOMContentLoaded', () => {
		switchSubTab('${param.enrStatus != null ? param.enrStatus : "TASKING"}');
	});
	
    function switchSubTab(type) {
//         const btns = document.querySelectorAll('.subtab-btn');
//         btns.forEach(btn => btn.classList.remove('active'));
//         if (type === 'TASKING') btns[0].classList.add('active');
//         if (type === 'COMPLETED') btns[1].classList.add('active');
//         if (type === 'DONE') btns[2].classList.add('active');
        
        // 카드 필터링
        const cards = document.querySelectorAll('.course-card');
        cards.forEach(card => {
			const status = (card.getAttribute('data-status') || '').toUpperCase();	// TASKING/COMPLETED/DONE
			const target = type;
			card.style.display = (status === target) ? '' : 'none';
		});
        
    	 // "현재 수강 중인 강좌가 없습니다." 메시지 토글
        const anyVisible = Array.from(cards).some(c => c.style.display !== 'none');
        const noCoursesEl = document.querySelector('.no-courses');
        if (noCoursesEl) {
          noCoursesEl.style.display = anyVisible ? 'none' : '';
        }
    }

    // ====== 페이징 (데모/실제 구현은 컨트롤러에서 바인딩) ======
    function prevPage() { /* 실제 구현시 AJAX 또는 location.href 변경 등 */ }
    function nextPage() { /* 실제 구현시 AJAX 또는 location.href 변경 등 */ }

    
    
    
	// FullCalendar 달력 초기화
	document.addEventListener('DOMContentLoaded', function() {
		var calendarEl = document.getElementById('fullcalendar');
		var calendar = new FullCalendar.Calendar(calendarEl, {
		initialView: 'dayGridMonth',
		locale: 'ko',
      
		// ===== 일정 조회 (로그인한 학생 USER_ID 기준) =====
		events: function(fetchInfo, successCallback, failureCallback) {
			fetch('${ctx}/calendar/events')
			.then(response => response.json())
			.then(data => successCallback(data))
			.catch(failureCallback);
		},

		// ===== 일정 등록 =====
		dateClick: function(info) {
			var calTitle = prompt(info.dateStr + ' 일정 제목은?');
			console.log(calTitle);
			if (calTitle) {
				fetch('${ctx}/calendar/events', {
					method: 'POST',
					headers: {'Content-Type': 'application/json'},
					body: JSON.stringify({ calTitle: calTitle, calStartDate: info.dateStr })
				})
				.then(res => {
					if (res.ok) {
					  calendar.refetchEvents();
					  alert('일정 등록 완료');
					} else {
					  alert('등록 실패');
					}
				});
			}
		},

		// ===== 일정 삭제 =====
		eventClick: function(info) {
			if (confirm('이 일정을 삭제할까요?')) {
				console.log(info.event.id);
				fetch('${ctx}/calendar/events/' + info.event.id, {
					method: 'DELETE'
				})
				.then(res => {
					if (res.ok) {
						calendar.refetchEvents();
						alert('삭제 완료');
					} else {
						alert('삭제 실패');
					}
				});
			}
		}
		});
		calendar.render();
	});
</script>
</body>
