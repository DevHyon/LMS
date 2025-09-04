<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!-- /// menu.jsp 인클루드 시작 /// -->
<%@ include file="../include/header.jsp"%>
<!-- /// menu.jsp 인클루드 끝 /// -->


<!DOCTYPE html>
<html lang="ko">
<head>
<link
	href="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.11/index.global.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.11/index.global.min.js"></script>
<meta charset="UTF-8">
<title>LMS 메인화면</title>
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
}

.subtab-btn.active {
	background: #2363e6;
	color: #fff;
	border: 1px solid #2363e6;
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

.paging {
	display: flex;
	justify-content: center;
	align-items: center;
	gap: 4px;
	margin-top: 4px;
}

.paging button {
	background: #fff;
	border: 1px solid #ccd5e4;
	border-radius: 6px;
	color: #5770aa;
	width: 34px;
	height: 32px;
	font-size: 1.08rem;
	margin: 0 2px;
	cursor: pointer;
	transition: background 0.1s, color 0.1s;
}

.paging button.active {
	background: #2363e6;
	color: #fff;
	font-weight: bold;
	border: 1.5px solid #2363e6;
}

.paging button:disabled {
	background: #f5f7fb;
	color: #a0adc8;
	cursor: default;
}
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
</head>
<body>
	<div class="main-wrap">

		<!-- 수강현황 박스 -->
		<div class="box">
			<div class="section-title">나의 수강현황</div>
			<!-- 탭 -->
			<div class="tabs">
				<button class="tab-btn active" id="tabCourseBtn"
					onclick="switchTab('course')">강좌</button>
				<!--             <button class="tab-btn" id="tabTimelineBtn" onclick="switchTab('timeline')">타임라인</button> -->
			</div>
			<!-- 서브탭 -->
			<div class="subtabs" id="subtabArea">
				<button class="subtab-btn active" onclick="switchSubTab('progress')">진행</button>
				<button class="subtab-btn" onclick="switchSubTab('wait')">대기</button>
				<button class="subtab-btn" onclick="switchSubTab('done')">종료</button>
			</div>
			<!-- 강좌 카드 2열 그리드 -->
			<div class="course-grid" id="courseGrid">
				<!-- JSP 데이터 바인딩 -->
				<c:forEach var="course" items="${courseList}">
					<div class="course-card">
						<div class="course-title">
							<c:out value="${course.title}" />
						</div>
						<div class="course-thumb">
<%-- 							<img src="<c:out value='${course.thumbUrl != null ? course.thumbUrl : "/images/university_logo.png"}'/>" alt="썸네일" /> --%>
								썸네일
						</div>
					</div>
				</c:forEach>
				<c:if test="${empty courseList}">
					<div class="no-courses">현재 수강 중인 강좌가 없습니다.</div>
				</c:if>
			</div>
			<!-- 페이징 -->
			<div class="paging" id="paging">
				<button onclick="prevPage()" id="prevPageBtn">&lt;</button>
				<button class="active">1</button>
				<button>2</button>
				<button onclick="nextPage()" id="nextPageBtn">&gt;</button>
			</div>
		</div>

		<!-- 달력 박스 -->
		<div class="calendar-wrap">
			<div id="fullcalendar"></div>
		</div>
	</div>

	<script>
    // ===== 탭/서브탭 바닐라 JS =====
    function switchTab(tab) {
        document.getElementById('tabCourseBtn').classList.toggle('active', tab === 'course');
        document.getElementById('tabTimelineBtn').classList.toggle('active', tab === 'timeline');
        // 실제 구현: tab에 따라 컨텐츠도 바꿔주면 됨
    }
    function switchSubTab(type) {
        const btns = document.querySelectorAll('.subtab-btn');
        btns.forEach(btn => btn.classList.remove('active'));
        if (type === 'progress') btns[0].classList.add('active');
        if (type === 'wait') btns[1].classList.add('active');
        if (type === 'done') btns[2].classList.add('active');
        // 실제 구현: AJAX로 데이터 바꿔주면 됨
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
        // 이벤트를 서버에서 받아오는 예시
        events: function(fetchInfo, successCallback, failureCallback) {
          fetch('/calendar/events') // 서버에서 JSON 배열 반환 (예: [{title:'테스트', start:'2025-07-23'}])
            .then(response => response.json())
            .then(data => successCallback(data))
            .catch(failureCallback);
        },
        dateClick: function(info) {
          // 클릭한 날짜에 일정 추가하는 팝업 예시
          var title = prompt(info.dateStr + '에 등록할 일정 제목은?');
          if (title) {
            fetch('/calendar/events', {
              method: 'POST',
              headers: {'Content-Type': 'application/json'},
              body: JSON.stringify({ title: title, start: info.dateStr })
            }).then(res => {
              if (res.ok) {
                calendar.refetchEvents();
                alert('일정이 등록되었습니다!');
              } else {
                alert('등록 실패');
              }
            });
          }
        },
        eventClick: function(info) {
          // 일정 클릭 시 삭제 예시
          if (confirm('이 일정을 삭제할까요?')) {
            fetch('/calendar/events/' + info.event.id, {
              method: 'DELETE'
            }).then(res => {
              if (res.ok) {
                calendar.refetchEvents();
                alert('삭제 완료!');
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
</html>


<!-- /// footer.jsp 인클루드 시작 /// -->
<%@ include file="../include/footer.jsp"%>
<!-- /// footer.jsp 인클루드 끝 /// -->

