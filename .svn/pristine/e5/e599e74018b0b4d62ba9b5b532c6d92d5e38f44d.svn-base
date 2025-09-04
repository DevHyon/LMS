<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ include file="../include/headerSchool.jsp"%>

<link href="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.11/index.global.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.11/index.global.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

<style>
.main-wrap {
  max-width: 1200px;
  margin: 40px auto 0 auto;
  padding: 0 12px;
}

/* ===== 통계 레이아웃 ===== */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr); /* 2열 */
  gap: 18px;
  margin-bottom: 28px;
}

.stat-card {
  background: #fff;
  border-radius: 14px;
  box-shadow: 0 2px 16px #e4eefd2f;
  padding: 22px;
}

.stat-title {
  margin-bottom: 16px;
  font-size: 1.05rem;
  font-weight: 700;
  color: #283d62;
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

<div class="main-wrap">

  <!-- ===== 통계 카드 (2개~4개 확장 가능) ===== -->
  <div class="stats-grid">
    <div class="stat-card">
      <div class="stat-title">사용자 접속 통계</div>
      <canvas id="chartUsers"></canvas>
    </div>

    <div class="stat-card">
      <div class="stat-title">페이지별 방문자 수</div>
      <canvas id="chartPages"></canvas>
    </div>

    <div class="stat-card">
      <div class="stat-title">월별 봉사 등록 건수</div>
      <canvas id="chartVolunteer"></canvas>
    </div>

    <div class="stat-card">
      <div class="stat-title">학과별 신청 인원</div>
      <canvas id="chartDept"></canvas>
    </div>
  </div>

  <!-- ===== 달력 ===== -->
  <div class="calendar-wrap">
    <div id="fullcalendar"></div>
  </div>
</div>

<script>
document.addEventListener('DOMContentLoaded', function() {

  /* ===== Chart.js 샘플 데이터 ===== */
  const userCtx = document.getElementById('chartUsers');
  new Chart(userCtx, {
    type: 'line',
    data: {
      labels: ['월','화','수','목','금','토','일'],
      datasets: [{
        label: '접속자 수',
        data: [22, 19, 11, 14, 20, 17, 12],
        fill: true,
        borderColor: 'rgba(123,97,255,1)',
        backgroundColor: 'rgba(123,97,255,0.2)',
        tension: 0.4
      }]
    }
  });

  const pageCtx = document.getElementById('chartPages');
  new Chart(pageCtx, {
    type: 'bar',
    data: {
      labels: ['공지사항','강의목록','수강신청','마이페이지','시설예약'],
      datasets: [{
        label: '방문자 수',
        data: [50, 30, 40, 28, 25],
        backgroundColor: 'rgba(156,39,176,0.4)',
        borderColor: 'rgba(156,39,176,1)',
        borderWidth: 1
      }]
    },
    options: { indexAxis: 'y' }
  });

  const volCtx = document.getElementById('chartVolunteer');
  new Chart(volCtx, {
    type: 'bar',
    data: {
      labels: ['1월','2월','3월','4월','5월'],
      datasets: [{
        label: '등록 건수',
        data: [3,7,5,9,4],
        backgroundColor: 'rgba(54,162,235,0.6)',
        borderColor: 'rgba(54,162,235,1)',
      }]
    }
  });

  const deptCtx = document.getElementById('chartDept');
  new Chart(deptCtx, {
    type: 'pie',
    data: {
      labels: ['컴퓨터공학','경영학','의학','교육학'],
      datasets: [{
        data: [12,9,7,5],
        backgroundColor: ['#42a5f5','#66bb6a','#ffca28','#ef5350']
      }]
    }
  });

  


	//FullCalendar 달력 초기화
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
