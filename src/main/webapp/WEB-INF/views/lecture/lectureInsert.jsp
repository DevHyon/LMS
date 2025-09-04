<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:choose>
    <c:when test="${role eq 'ROLE_PROFESSOR'}">
        <jsp:include page="../include/headerProfessor.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_SCHOOL'}">
        <jsp:include page="../include/headerSchool.jsp" />
    </c:when>
</c:choose>

<style>
    .container {
        max-width: 540px;
        margin: 40px auto 0 auto;
        background: #fff;
        padding: 32px;
        border-radius: 18px;
        box-shadow: 0 4px 18px rgba(0,0,0,0.08);
    }
    h2 {
        margin-bottom: 24px;
        color: #183153;
        text-align: center;
        letter-spacing: 2px;
    }
    .form-group { margin-bottom: 18px; }
    label { display: block; margin-bottom: 8px; font-weight: 600; }
    input, select, textarea {
        width: 100%; padding: 10px 12px; border: 1px solid #d2dae3;
        border-radius: 8px; box-sizing: border-box;
    }
    .btn-submit {
        background: #356eea; color: #fff; font-weight: 700;
        padding: 12px 0; border: none; border-radius: 8px;
        width: 100%; font-size: 1.08rem; cursor: pointer;
        transition: background .2s;
    }
    .btn-submit:hover { background: #254db7; }
</style>

<!-- JSP 데이터를 JS로 전달 (VO 필드명과 완전히 맞춤) -->
<script>
    // 학과 + 과목리스트 (과목에는 반드시 subCredit 포함!)
    var deptList = [
        <c:forEach var="dept" items="${deptList}" varStatus="status">
            {
                deptCode: "${dept.deptCode}",
                deptName: "${dept.deptName}",
                subjectsList: [
                    <c:forEach var="sub" items="${dept.subjectsList}" varStatus="s">
                        { subCode: "${sub.subCode}", subName: "${sub.subName}", subCredit: ${sub.subCredit} }
                        <c:if test="${!s.last}">,</c:if>
                    </c:forEach>
                ]
            }
            <c:if test="${!status.last}">,</c:if>
        </c:forEach>
    ];

    // 전공 시간표 (subCredit == 3)
    var majorList = [
        <c:forEach var="item" items="${majorList}" varStatus="s">
            { name: "${item.codeName}", value: "${item.codeId}" }
            <c:if test="${!s.last}">,</c:if>
        </c:forEach>
    ];
    // 교양 시간표 (subCredit == 2)
    var cultureList = [
        <c:forEach var="item" items="${cultureList}" varStatus="s">
            { name: "${item.codeName}", value: "${item.codeId}" }
            <c:if test="${!s.last}">,</c:if>
        </c:forEach>
    ];
</script>

<script>
document.addEventListener('DOMContentLoaded', function() {
    var deptCodeSelect = document.getElementById('deptCode');
    var subCodeSelect = document.getElementById('subCode');
    var lecScheduleSelect = document.getElementById('lecSchedule');

    deptCodeSelect.addEventListener('change', function() {
        var selectedDeptCode = deptCodeSelect.value;
        var dept = deptList.find(function(d) { return d.deptCode === selectedDeptCode; });
        subCodeSelect.innerHTML = '';
        
        console.log('selectedDeptCode:', selectedDeptCode);
        console.log('dept:', dept);
        console.log('dept.subjectsList:', dept.subjectsList);
        console.log('dept.subjectsList.length:', dept.subjectsList.length);
        
        
        if (!dept || !dept.subjectsList || dept.subjectsList.length === 1) {
            var option = document.createElement('option');
            option.value = '';
            option.textContent = '해당 학과에 과목이 없습니다';
            subCodeSelect.appendChild(option);
            lecScheduleSelect.innerHTML = '<option value="">과목을 먼저 선택하세요</option>';
            return;
        }
        var option = document.createElement('option');
        option.value = '';
        option.textContent = '선택';
        subCodeSelect.appendChild(option);
        dept.subjectsList.forEach(function(sub) {
            var option = document.createElement('option');
            option.value = sub.subCode;
            
 console.log('option.value:', option.value);
 console.log('sub.subCode:', sub.subCode);
            option.textContent = sub.subName + " (" + sub.subCode + ")" + "";
            subCodeSelect.appendChild(option);
        });
        lecScheduleSelect.innerHTML = '<option value="">과목을 먼저 선택하세요</option>';
    });

    subCodeSelect.addEventListener('change', function() {
        var selectedDeptCode = deptCode.value;
        var dept = deptList.find(function(d) { return d.deptCode === selectedDeptCode; });
        if (!dept) {
            lecScheduleSelect.innerHTML = '<option value="">과목을 먼저 선택하세요</option>';
            return;
        }
        var selectedSubCode = subCodeSelect.value;
        var sub = dept.subjectsList.find(function(s) { return s.subCode === selectedSubCode; });
        
        console.log('#####selectedSubCode:', selectedSubCode);
        console.log('#####sub:', sub);

        lecScheduleSelect.innerHTML = '';
        if (!sub) {
            lecScheduleSelect.innerHTML = '<option value="">해당 과목에 강의 시간표가 없습니다</option>';
            return;
        }

        
        var scheduleList = [];
        if (sub.subCredit == 2) {
            scheduleList = cultureList;
	        console.log('cultureList:', cultureList);
        } else if (sub.subCredit == 3) {
            scheduleList = majorList;
	        console.log('majorList:', majorList);
        } else {
            lecScheduleSelect.innerHTML = '<option value="">해당 과목에 강의 시간표가 없습니다</option>';
            return;
        }

        var option = document.createElement('option');
        option.value = '';
        option.textContent = '선택';
        lecScheduleSelect.appendChild(option);
		
        console.log('@@@@lecScheduleSelect:', lecScheduleSelect);
        
        scheduleList.forEach(function(item){
            var opt = document.createElement('option');
            opt.value = item.value;
 console.log(opt.value);
            opt.textContent = item.name;
            lecScheduleSelect.appendChild(opt);
        });
    });
    
    document.getElementById('lectureForm').addEventListener('submit', function(e){
        var deptCode = document.getElementById('deptCode').value;
        var subCode = document.getElementById('subCode').value;
        var lecSchedule = document.getElementById('lecSchedule').value;
        var lecProfessorName = document.getElementById('lecProfessorName').value;
        var lecSemester = document.getElementById('lecSemester').value;
        var classroomId = document.getElementById('classroomId').value;
        var lecCapacity = document.getElementById('lecCapacity').value;
        var lecSchedule = document.getElementById('lecSchedule').value;
        var lecStartDate = document.getElementById('lecStartDate').value;
        var lecEndDate = document.getElementById('lecEndDate').value;
        var lecStatus = document.getElementById('lecStatus').value;
        var lecRegistrant = document.getElementById('lecRegistrant').value;
        var lecDays = document.getElementById('lecDays').value;
        var uploadFiles = document.getElementById('uploadFiles').value;
        
        console.log('deptCode 값:', deptCode);
        console.log('deptCode 타입:', typeof deptCode);
        
        console.log('subCode 값:', subCode);
        console.log('subCode 타입:', typeof subCode);
        
        console.log('lecProfessorName 값:', lecProfessorName);
        console.log('lecProfessorName 타입:', typeof lecProfessorName);
        
        console.log('lecSemester 값:', lecSemester);
        console.log('lecSemester 타입:', typeof lecSemester);
        
        console.log('classroomId 값:', classroomId);
        console.log('classroomId 타입:', typeof classroomId);
        
        console.log('lecCapacity 값:', lecCapacity);
        console.log('lecCapacity 타입:', typeof lecCapacity);
        
        console.log('lecSchedule 값:', lecSchedule);
        console.log('lecSchedule 타입:', typeof lecSchedule);
        
        console.log('lecStartDate 값:', lecStartDate);
        console.log('lecStartDate 타입:', typeof lecStartDate);
        
        console.log('lecEndDate 값:', lecEndDate);
        console.log('lecEndDate 타입:', typeof lecEndDate);
        
        console.log('lecStatus 값:', lecStatus);
        console.log('lecStatus 타입:', typeof lecStatus);
        
        console.log('lecRegistrant 값:', lecRegistrant);
        console.log('lecRegistrant 타입:', typeof lecRegistrant);
        
        console.log('lecDays 값:', lecDays);
        console.log('lecDays 타입:', typeof lecDays);
        
        console.log('uploadFiles 값:', uploadFiles);
        console.log('uploadFiles 타입:', typeof uploadFiles);

        // !deptCode || !subCode || !lecSchedule
        if(!deptCode || !subCode || !lecSchedule) {
            alert("학과, 과목, 시간표를 반드시 선택하세요!");
            focus();
            e.preventDefault();
            return false;
        }
    });

});
</script>

<c:set var="ctx" value="${pageContext.request.contextPath}" />
<div class="container">
    <h2>강의 등록</h2>
    <form id="lectureForm" enctype="multipart/form-data" action="${ctx}/professor/lectureInsertForm.do" method="post">
        <!-- 학과 선택 -->
        <div class="form-group">
            <label for="deptCode">학과</label>
            <select id="deptCode" name="deptCode">
                <option value="">선택</option>
                <c:forEach var="dept" items="${deptList}">
                    <option value="${dept.deptCode}">${dept.deptName}</option>
                </c:forEach>
            </select>
        </div>
        <!-- 과목 선택 -->
        <div class="form-group">
            <label for="subCode">과목코드</label>
            <select id="subCode" name="subCode">
            	<option value="">선택</option>
            </select>
        </div>
        <!-- 교수명 -->
        <div class="form-group">
            <label for="lecProfessorName">교수명</label>
            <input type="text" id="lecProfessorName" name="lecProfessorName" required>
        </div>
        <!-- 개설학기 -->
        <div class="form-group">
            <label for="lecSemester">개설 학기</label>
            <input type="text" id="lecSemester" name="lecSemester" placeholder="예: 2025-1학기" required>
        </div>
        <!-- 강의실 -->
        <div class="form-group">
            <label for="classroomId">강의실</label>
            <input type="text" id="classroomId" name="classroomId" required>
        </div>
        <!-- 수강정원 -->
        <div class="form-group">
            <label for="lecCapacity">수강정원</label>
            <input type="number" id="lecCapacity" name="lecCapacity" min="1" required>
        </div>
        <!-- 강의 시간표 -->
        <div class="form-group">
            <label for="lecSchedule">강의 시간표</label>
            <select id="lecSchedule" name="lecSchedule">
            	<option value="">선택</option>
            </select>
        </div>
        <!-- 개강일 -->
        <div class="form-group">
            <label for="lecStartDate">개강일</label>
            <input type="date" id="lecStartDate" name="lecStartDate" required>
        </div>
        <!-- 종강일 -->
        <div class="form-group">
            <label for="lecEndDate">종강일</label>
            <input type="date" id="lecEndDate" name="lecEndDate" required>
        </div>
        <!-- 강의 상태 -->
        <div class="form-group">
            <label for="lecStatus">강의 상태</label>
            <select id="lecStatus" name="lecStatus" required>
                <option value="">선택</option>
                <option value="Y">개설</option>
                <option value="N">폐강</option>
            </select>
        </div>
        <!-- 등록자 -->
        <div class="form-group">
            <label for="lecRegistrant">등록자(사번 등)</label>
            <input type="number" id="lecRegistrant" name="lecRegistrant" value="${userId}" readonly>
        </div>
        <!-- 강의 일수 -->
        <div class="form-group">
            <label for="lecDays">강의 일수</label>
            <input type="number" id="lecDays" name="lecDays" min="1" required>
        </div>
        <!-- 강의계획서 첨부 -->
        <div class="form-group">
            <label for="uploadFiles">강의계획서 첨부</label>
            <input type="file" id="uploadFiles" name="uploadFiles" multiple accept="*/*">
        </div>
        <button type="submit" class="btn-submit">등록하기</button>
    </form>
</div>
