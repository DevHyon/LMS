<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../include/headerStudent.jsp" %>

<style>
.main-flex {
	display: flex;
	gap: 24px;
}

.container {
	flex: 2;
	background: #fff;
	border-radius: 22px;
	box-shadow: 0 4px 16px rgba(0, 0, 0, 0.10);
	padding: 28px 24px;
	margin-bottom: 28px;
}

.right-panel {
	flex: 1;
	background: #f8fafc;
	border-radius: 22px;
	box-shadow: 0 4px 14px rgba(0, 0, 0, 0.05);
	padding: 24px;
	min-width: 320px;
}

.title {
	font-size: 2rem;
	font-weight: 700;
	color: #234087;
	margin-bottom: 10px;
	letter-spacing: 1px;
}

.filters {
	display: flex;
	flex-wrap: nowrap;
	gap: 12px;
	margin-bottom: 20px;
	align-items: center;
}

.filters select, .filters input[type="text"] {
	padding: 6px 10px;
	border-radius: 7px;
	border: 1px solid #d2dae3;
	font-size: 0.95rem;
	max-width: 140px;
}

.filters label {
	margin-right: 4px;
	font-size: 0.95rem;
	white-space: nowrap;
}

.radio-group {
	display: flex;
	gap: 8px;
	flex-wrap: nowrap;
	white-space: nowrap;
}

table {
	width: 100%;
	border-collapse: separate;
	border-spacing: 0;
	margin-bottom: 12px;
	font-size: 1rem;
}

th, td {
	padding: 11px 8px;
	border-bottom: 1px solid #e0e4ef;
	text-align: center;
}

th {
	background: #f7faff;
	font-weight: 700;
	color: #375b94;
}

tr:last-child td {
	border-bottom: none;
}

.btn-add {
	background: #406be7;
	color: #fff;
	border: none;
	border-radius: 7px;
	padding: 7px 18px;
	font-size: 1rem;
	cursor: pointer;
	transition: background 0.15s;
}

.btn-add:hover {
	background: #234eb4;
}

.btn-submit {
	background: #2da55d;
	color: #fff;
	font-weight: 700;
	border: none;
	border-radius: 10px;
	width: 100%;
	font-size: 1.13rem;
	margin-top: 12px;
	padding: 12px 0;
	cursor: pointer;
	transition: background 0.2s;
}

.btn-submit:hover {
	background: #227e46;
}

.timetable {
	width: 100%;
	border-collapse: collapse;
	margin-top: 16px;
}

.timetable th, .timetable td {
	border: 1px solid #e0e4ef;
	text-align: center;
	padding: 9px 3px;
	min-width: 70px;
}

.timetable th {
	background: #f0f6ff;
	font-weight: 600;
}

.timetable td.filled-cell {
	background: #356eea !important;
	color: #fff !important;
	border: 2px solid #2a56c4 !important;
	transition: background 0.18s;
}

.lecture-chip {
	display: inline-block;
	background: transparent;
	color: #fff;
	border-radius: 9px;
	padding: 3px 8px;
	font-size: 0.92rem;
	margin: 1px 0;
	font-weight: 600;
}

.del-btn {
	background: none;
	border: none;
	color: #e95454;
	cursor: pointer;
	margin-left: 2px;
}

.btn-add.disabled {
	background: #c0c4cc;
	color: #666;
	cursor: not-allowed;
}
</style>

<div class="main-flex">
    <!-- 좌측: 과목목록 -->
    <div class="container">
        <div class="title">수강신청</div>
        <div class="filters">
            <label>학과</label>
            <select id="filterDept">
                <option value="">전체</option>
                <c:forEach var="dept" items="${deptList}">
                    <option value="${dept.deptCode}">${dept.deptName}</option>
                </c:forEach>
            </select>
            <label>과목명</label>
            <input type="text" id="filterName" placeholder="검색어 입력">
            <label>유형</label>
            <div class="radio-group" id="filterType">
                <label><input type="radio" name="type" value="" checked>전체</label>
                <label><input type="radio" name="type" value="MAJOR_REQ">전공필수</label>
                <label><input type="radio" name="type" value="MAJOR_SEL">전공선택</label>
                <label><input type="radio" name="type" value="GEN_REQ">교양필수</label>
                <label><input type="radio" name="type" value="GEN_SEL">교양선택</label>
            </div>
        </div>
        <table id="subjectTable">
            <thead>
                <tr>
                    <th>과목코드</th>
                    <th>과목명</th>
                    <th>학점</th>
                    <th>담당교수</th>
                    <th>유형</th>
                    <th>시간</th>
                    <th></th>
                </tr>
            </thead>
            <tbody id="subjectTbody">
                <c:forEach var="subject" items="${subjectList}">
                    <tr 
                        data-dept="${subject.deptCode}" 
                        data-type="${subject.subType}" 
                        data-name="${subject.subName}">
                        <td>${subject.subCode}</td>
                        <td>${subject.subName}</td>
                        <td>${subject.subCredit}</td>
                        <td>${subject.lecProfessorName}</td>
                        <td>
                        	<c:choose>
                        		<c:when test="${subject.subType == 'MAJOR_REQ'}">전공필수</c:when>
                        		<c:when test="${subject.subType == 'MAJOR_SEL'}">전공선택</c:when>
                        		<c:when test="${subject.subType == 'GEN_REQ'}">교양필수</c:when>
                        		<c:when test="${subject.subType == 'GEN_SEL'}">교양선택</c:when>
                        	</c:choose>
                        </td>
                        <td>${subject.lecSchedule}</td>
                        <td><button type="button" class="btn-add" 
                            data-code="${subject.subCode}"
                            data-lecid="${subject.lecId}"
                            data-name="${subject.subName}"
                            data-credit="${subject.subCredit}"
                            data-type="${subject.subType}"
                            data-prof="${subject.lecProfessorName}"
                            data-schedule="${subject.lecSchedule}">담기</button></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
    <!-- 우측: 시간표/신청목록 -->
    <div class="right-panel">
        <div style="font-weight:600;font-size:1.15rem;margin-bottom:7px;">내 시간표</div>
        <div id="creditInfo" style="margin-bottom:8px;color:#375b94;">현재 학점: 0 / 18</div>
        <table class="timetable" id="myTimetable">
            <thead>
                <tr>
                    <th>시간</th>
                    <th>월</th>
                    <th>화</th>
                    <th>수</th>
                    <th>목</th>
                    <th>금</th>
                </tr>
            </thead>
            <tbody>
                <%-- **여기 반드시 숫자만!** --%>
                <c:forEach var="i" begin="1" end="8">
                    <tr>
                        <td>${i}교시</td>
                        <td data-day="월" data-period="${i}"></td>
                        <td data-day="화" data-period="${i}"></td>
                        <td data-day="수" data-period="${i}"></td>
                        <td data-day="목" data-period="${i}"></td>
                        <td data-day="금" data-period="${i}"></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <form id="submitForm" action="courseRegistrationFormInsert.do" method="post">
            <input type="hidden" name="codes" id="hiddenCodes">
            <input type="hidden" name="lecIds" id="hiddenLecIds">
            <!-- CSRF -->
    		<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
            <button type="submit" class="btn-submit" style="margin-top: 18px;">수강신청</button>
        </form>
    </div>
</div>

<script>

const MAX_CREDITS = 18;
const selected = {}; // lecId -> { code, lecId, credit }

function getTotalCredits() {
    return Object.values(selected).reduce((sum, v) => sum + (parseInt(v.credit, 10) || 0), 0);
}

// 실시간 학점 보여주기
function refreshCreditInfo() {
    const now = getTotalCredits();
    const info = document.getElementById("creditInfo");
    if (info) info.textContent = "현재 학점: " + now + " / " + MAX_CREDITS;
}

// 수강신청 버튼 클릭 시
document.getElementById("submitForm").addEventListener("submit", function(e) {
    const codes = document.getElementById("hiddenCodes").value.trim();
    const lecIds = document.getElementById("hiddenLecIds").value.trim();
    if (!codes) {
        e.preventDefault();
        alert("담은 과목이 없습니다. 과목을 담은 뒤 신청하세요.");
        return;
    }
 	// 선택 학점 최종 검증
    const total = getTotalCredits();
    if (total > MAX_CREDITS) {
        e.preventDefault();
        alert("최대 18학점까지만 신청할 수 있습니다.");
        return;
    }
    // 더블클릭 방지
    const btn = this.querySelector(".btn-submit");
    if (btn) {
        btn.disabled = true;
        btn.textContent = "신청 중...";
    }
});

// [필터링]
function filterSubjects() {
    const dept = document.getElementById("filterDept").value;
    const name = document.getElementById("filterName").value.toLowerCase();
    const type = document.querySelector('input[name="type"]:checked').value;
    document.querySelectorAll("#subjectTbody tr").forEach(tr => {
        const trDept = tr.getAttribute("data-dept");
        const trName = tr.getAttribute("data-name").toLowerCase();
        const trType = tr.getAttribute("data-type");
        let show = true;
        if(dept && trDept !== dept) show = false;
        if(type && trType !== type) show = false;
        if(name && !trName.includes(name)) show = false;
        tr.style.display = show ? "" : "none";
    });
}

// 이벤트 발생
document.getElementById("filterDept").addEventListener("change", filterSubjects);
document.getElementById("filterName").addEventListener("input", filterSubjects);
document.querySelectorAll('input[name="type"]').forEach(r => r.addEventListener("change", filterSubjects));

const timetable = {};
function getPeriods(schedule) {
    // 예: "월 1-3교시, 수 2교시" => [{day: "월", period: 1}, {day: "월", period: 2}, ...]
    let result = [];
    if(!schedule) return result;
    // 쉼표로 분리해서 각각 파싱
    schedule.split(',').forEach(part => {
        part = part.trim();
        // "월 1-3교시" 또는 "월 2교시"
        let dayMatch = part.match(/^([월화수목금])\s*(\d+)(?:-(\d+))?교시$/);
        if(dayMatch) {
            let day = dayMatch[1];
            let start = parseInt(dayMatch[2], 10);
            let end = dayMatch[3] ? parseInt(dayMatch[3], 10) : start;
            for(let p = start; p <= end; p++) {
                result.push({day, period: p});
            }
        }
    });
    return result;
}

function hasConflict(schedule) {
    const periods = getPeriods(schedule);
    for(const {day, period} of periods) {
		const  exist = timetable[day + "_" + period];
        if(exist && exist !== lecId) return true;
    }
    return false;
}

// 시간표 담기
function addToTimetable(lecId, name, schedule, credit, prof) {
	  const periods = getPeriods(schedule);
	  periods.forEach(({day, period}) => {
	    timetable[day + "_" + period] = lecId;
	    const cell = document.querySelector('td[data-day="' + day + '"][data-period="' + period + '"]');
	    if (cell) {
	      cell.innerHTML =
	        '<div class="lecture-chip">' +
	          '<div style="font-size:0.88rem; font-weight:700;">' + name + '</div>' +
	          '<div style="font-size:0.78rem;">' + prof + '</div>' +
	          '<button class="del-btn" title="제거" onclick="removeFromTimetable(\'' + lecId + '\');return false;">×</button>' + 
	        '</div>';
	      cell.classList.add("filled-cell");
	    }
	  });
	}


// 시간표 담은거 삭제
function removeFromTimetable(lecId) {
	  // timetable에서 해당 lecId 지우기
	  for (let key in timetable) {
	    if (timetable[key] === lecId) {
	      delete timetable[key];
	      const [day, period] = key.split("_");
	      const cell = document.querySelector('td[data-day="' + day + '"][data-period="' + period + '"]');
	      if (cell) {
	        cell.innerHTML = "";
	        cell.classList.remove("filled-cell");
	      }
	    }
	  }

	  // 담기 버튼 다시 활성화 (lecId 기준)
	  const btn = document.querySelector('.btn-add[data-lecid="' + lecId + '"]');
	  if (btn) {
	    btn.disabled = false;
	    btn.classList.remove("disabled");
	  }

	  // 선택 상태/학점 갱신
	  delete selected[lecId];
	  refreshCreditInfo();
	  updateHiddenFields();
	}


function updateHiddenFields() {
	const codes  = Object.values(selected).map(v => v.code);
	const lecIds = Object.values(selected).map(v => v.lecId);
	document.getElementById("hiddenCodes").value  = Array.from(new Set(codes)).join(",");
	document.getElementById("hiddenLecIds").value = Array.from(new Set(lecIds)).join(",");
}


// 이벤트 위임으로 "담기" 버튼 처리
document.getElementById("subjectTbody").addEventListener("click", function(e) {
    if (e.target && e.target.classList.contains("btn-add")) {
        const btn = e.target;
        const code = btn.getAttribute("data-code");
        const lecId = btn.getAttribute("data-lecid");
        const name = btn.getAttribute("data-name");
        const credit = parseInt(btn.getAttribute("data-credit"), 10) || 0;
        const prof = btn.getAttribute("data-prof");
        const schedule = btn.getAttribute("data-schedule");
        
        // 학점 제한 확인
        const nextTotal = getTotalCredits() + (selected[lecId] ? 0 : credit);
        if (nextTotal > MAX_CREDITS) {
            alert("최대 18학점까지만 담을 수 있습니다.\n현재: " + getTotalCredits() + "학점, 추가하려는 과목: " + credit + "학점");
            return;
        }
        
        if(hasConflict(schedule)) {
            alert("이미 시간표에 중복되는 강의가 있습니다.");
            return;
        }
        
        addToTimetable(lecId, name, schedule, credit, prof);
        
        // 선택 학점 반영 + 표시 갱신
        selected[lecId] = { code, lecId, credit };
        refreshCreditInfo();
        updateHiddenFields();
        
        // 버튼 비활성화
        btn.disabled = true;
        btn.classList.add("disabled");
    }
});


</script>

