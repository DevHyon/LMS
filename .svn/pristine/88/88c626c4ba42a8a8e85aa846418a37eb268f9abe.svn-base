<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../include/headerSchool.jsp" %>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

    <style>
        .container {
            max-width: 600px;
            margin: auto;
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            margin-bottom: 20px;
        }
        label {
            margin-top: 14px;
            display: block;
            font-weight: bold;
        }
        input, select, textarea {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            border: 1px solid #ccc;
            border-radius: 8px;
        }
        .btn-submit {
            margin-top: 24px;
            width: 100%;
            padding: 12px;
            background-color: #4CAF50;
            border: none;
            color: white;
            font-size: 16px;
            border-radius: 8px;
            cursor: pointer;
        }
        
        /* 활성화 상태 */
		.active-btn {
		    background-color: #4CAF50;
		    color: white;
		}
		
		.active-btn:hover {
		    background-color: #45a049;
		}
        
        /* 비활성화 상태 */
		.disabled-btn {
		    background-color: #ccc;
		    color: #666;
		    cursor: not-allowed;
		}
        
        .msg {
            margin-top: 16px;
            text-align: center;
            font-weight: bold;
            color: green;
        }
        
        #subCodeSearchBtn {
        	background-color: skyblue;
        }
        
        .search-row {
        	display: flex;
        	gap: 8px;
        	align-items: center;
        }
    </style>
    <script>
    	document.addEventListener("DOMContentLoaded", function() {
    		
    		const subCodeSearchInput = document.getElementById("subCodeSearch");
    		const subCodeSearchBtn = document.getElementById("subCodeSearchBtn");
    		const subCodeInput = document.getElementById("subCode");
    		const msgBox = document.getElementById("searchResultMsg");
    		const submitBtn = document.getElementById("submitBtn");
    		
    		subCodeSearchInput.addEventListener("input", () => {
    			
    		});
    		
    		subCodeSearchBtn.addEventListener("click", () => {
    			
    			const subCode = subCodeSearchInput.value.trim();
    			
    			$.ajax({
    				url: "/school/subCodeSearch.do",
    				contentType: "text/plain",
    				data: subCode,
    				type: "post",
    				dataType: "text",
    				success: function(result) {
    					if(result == "success") {
    						msgBox.textContent = "✅ 사용 가능한 학과코드입니다.";
    	                    msgBox.style.color = "green";
    	                    
    	                    // 값 복사 및 고정
    	                    subCodeInput.value = subCode;
    	                    subCodeInput.readOnly = true;
    	                    subCodeInput.style.backgroundColor = "#eee";
    	                    
    	                    // 검색 입력 비활성화
    	                    subCodeSearchInput.disabled = true;
    	                    subCodeSearchInput.style.backgroundColor = "#eee";
    	                    subCodeSearchBtn.disabled = true;
    	                    
    	                    // 등록 버튼 활성화
    	                    submitBtn.disabled = false;
    	                    submitBtn.classList.remove("disabled-btn");
    	                    submitBtn.classList.add("active-btn");
    					}
    					else {
    						msgBox.textContent = "❌ 이미 존재하는 학과코드입니다.";
    	                    msgBox.style.color = "red";
    	                    submitBtn.disabled = true;
    	                    submitBtn.classList.remove("active-btn");
    	                    submitBtn.classList.add("disabled-btn");
    					}
    				}
    			});
    			
    		});
    		
    		
    	});
    </script>
<div class="container">
    <h2>과목 등록</h2>
    <form id="subForm" action="subInsertForm.do" method="post">
        <label for="deptCode">학과명</label>
        <select id="deptCode" name="deptCode" required>
        	<option value="">선택</option>
        	<c:forEach var="type" items="${subjectTypeList}">
        		<option value="${type.deptCode}">${type.deptName}</option>
        	</c:forEach>
        </select>

        <label for="subCodeSearch">과목코드 검색</label>
        <div class="search-row">
	        <input type="text" id="subCodeSearch" name="subCodeSearch" required>
	        <input type="button" id="subCodeSearchBtn" value="검색">
        </div>
        <div id="searchResultMsg" style="margin-top: 8px; font-weight: bold;"></div>
        
        <label for="subCode">과목코드</label>
        <input type="text" id="subCode" name="subCode" required>

        <label for="subName">과목명</label>
        <input type="text" id="subName" name="subName" required>

        <label for="subCredit">학점</label>
        <select id="subCredit" name="subCredit" required>
        	<option value="">선택</option>
        	<option value=2>2</option>
        	<option value=3>3</option>
        </select>

        <label for="subType">과목유형</label>
        <select id="subType" name="subType" required>
            <option value="">선택</option>
            <option value="MAJOR_REQ">전·필</option>
            <option value="MAJOR_SEL">전·선</option>
            <option value="GEN_REQ">교·필</option>
            <option value="GEN_SEL">교·선</option>
        </select>

        <label for="subDescription">과목 설명</label>
        <textarea id="subDescription" name="subDescription" rows="3"></textarea>

        <label for="semesterOffered">개설학기</label>
        <input type="text" id="semesterOffered" name="semesterOffered" placeholder="예: 2025-1">

        <label for="subRegistrant">등록자 ID</label>
        <input type="number" id="subRegistrant" name="subRegistrant" value="${userId}" readonly>

        <label for="subStatus">과목상태</label>
        <select id="subStatus" name="subStatus">
            <option value="Y">활성</option>
            <option value="N">비활성</option>
        </select>

        <button type="submit" class="btn-submit disabled-btn" id="submitBtn" disabled>등록</button>
    </form>
</div>

