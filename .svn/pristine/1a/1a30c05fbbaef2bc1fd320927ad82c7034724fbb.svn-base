<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<jsp:include page="../include/headerSchool.jsp" />

<!-- /// body 시작 /// -->
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <style>
        .container {
            max-width: 500px;
            margin: 60px auto;
            background-color: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 24px;
        }

        label {
            display: block;
            margin-top: 16px;
            font-weight: bold;
        }

        input[type="text"] {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            border: 1px solid #ccc;
            border-radius: 8px;
            box-sizing: border-box;
        }

        .btn-submit {
            margin-top: 24px;
			width: 100%;
			padding: 12px;
			font-size: 16px;
			border-radius: 8px;
			cursor: pointer;
			border: none;
			transition: background-color 0.3s ease;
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
        
        .search-box {
		    display: flex;
		    gap: 8px; /* 요소 사이 간격 */
		    margin-bottom: 20px;
		}
		
		.search-box input[type="text"] {
		    flex: 1; /* 너비 100%로 확장 */
		    padding: 10px;
		    border: 1px solid #ccc;
		    border-radius: 8px;
		}
		
		.search-box input[type="button"] {
		    padding: 10px 20px;
		    background-color: #007bff;
		    border: none;
		    color: white;
		    border-radius: 8px;
		    cursor: pointer;
		}
		
		.search-box input[type="button"]:hover {
		    background-color: #0056b3;
		}
		        
    </style>
	<script>
	document.addEventListener("DOMContentLoaded", function () {
	    const deptSearchInput = document.getElementById("deptSearch");
	    const deptCodeInput = document.getElementById("deptCode");
	    const searchBtn = document.getElementById("deptSearchBtn");
	    const submitBtn = document.getElementById("submitBtn");
	    const msgBox = document.getElementById("searchResultMsg");

	    deptSearchInput.addEventListener("input", () => {
	        submitBtn.disabled = true;
	        submitBtn.classList.remove("active-btn");
	        submitBtn.classList.add("disabled-btn");
	        msgBox.textContent = "";
	        deptCodeInput.value = "";
	    });

	    searchBtn.addEventListener("click", () => {
	        const deptCode = deptSearchInput.value.trim();

	        $.ajax({
	            url: "/school/deptSearch.do",
	            contentType: "text/plain",
	            data: deptCode,
	            type: "post",
	            dataType: "text",
	            success: function (result) {
	                if (result === "success") {
	                    msgBox.textContent = "✅ 사용 가능한 학과코드입니다.";
	                    msgBox.style.color = "green";

	                    // 값 복사 및 고정
	                    deptCodeInput.value = deptCode;
	                    deptCodeInput.readOnly = true;
	                    deptCodeInput.style.backgroundColor = "#eee";

	                    // 검색 입력 비활성화
	                    deptSearchInput.disabled = true;
	                    deptSearchInput.style.backgroundColor = "#eee";
	                    searchBtn.disabled = true;

	                    // 등록 버튼 활성화
	                    submitBtn.disabled = false;
	                    submitBtn.classList.remove("disabled-btn");
	                    submitBtn.classList.add("active-btn");
	                } else {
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
    <h2>학과 등록</h2>
    <div class="search-box">
	    <input type="text" id="deptSearch" name="deptSearch" placeholder="학과코드 검색">
	    <input type="button" id="deptSearchBtn" value="검색">
    </div>
    <div id="searchResultMsg" style="margin-top: 8px; font-weight: bold;"></div>
    <form id="deptForm" action="deptInsertForm.do" method="post">
        <label for="deptCode">학과 코드</label>
        <input type="text" id="deptCode" name="deptCode" required readonly style="background-color: #eee;">
        <label for="deptName">학과명</label>
        <input type="text" id="deptName" name="deptName" required placeholder="학과명 입력">
        <label for="deptOffice">학과 사무실 위치</label>
        <input type="text" id="deptOffice" name="deptOffice" placeholder="사무실 위치 입력(선택)">
        <label for="deptTel">학과 전화번호</label>
        <input type="text" id="deptTel" name="deptTel" placeholder="학과 전화번호 입력(선택)">


        <button type="submit" class="btn-submit disabled-btn" id="submitBtn" disabled>등록</button>
    </form>

    <div class="msg" id="msgBox"></div>
</div>
<!-- /// body 끝 /// -->
