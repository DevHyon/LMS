<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<link rel="icon" href="/favicon.ico" type="image/x-icon">
<script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <meta charset="UTF-8">
    <title>LMS 로그인</title>
    <style>
        body {
            background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
            font-family: 'Segoe UI', 'Malgun Gothic', Arial, sans-serif;
            margin: 0;
            padding: 0;
            min-height: 100vh;
        }
        .login-container {
            background: #fff8f3;
            width: 350px;
            margin: 80px auto;
            padding: 40px 30px 30px 30px;
            border-radius: 18px;
            box-shadow: 0 6px 24px rgba(120, 190, 255, 0.18);
        }
        .lms-title {
            text-align: center;
            margin-bottom: 25px;
            font-size: 2.0rem;
            font-weight: 700;
            color: #3d7fa6;
            letter-spacing: 1px;
        }
        .logo {
            display: block;
            margin: 0 auto 8px auto;
            width: 60px;
            height: 60px;
            background: #fbe6ff;
            border-radius: 50%;
            box-shadow: 0 2px 10px #f1b7ff2e;
            background-image: url('https://cdn-icons-png.flaticon.com/512/3135/3135768.png'); /* 임시 LMS 아이콘 */
            background-repeat: no-repeat;
            background-position: center;
            background-size: 58%;
        }
        label {
            font-size: 1rem;
            color: #3d7fa6;
            margin-bottom: 4px;
            display: block;
            font-weight: 500;
        }
        input[type="text"], input[type="password"] {
            width: 100%;
            padding: 12px 10px;
            border: 1.5px solid #e2eafc;
            border-radius: 8px;
            background: #f6faff;
            margin-bottom: 20px;
            font-size: 1rem;
            transition: border 0.2s;
        }
        input:focus {
            border: 1.5px solid #6fa3ef;
            outline: none;
            background: #eef6fb;
        }
        .login-btn {
            width: 100%;
            background: linear-gradient(90deg, #89f7fe 0%, #66a6ff 100%);
            color: #3867b4;
            border: none;
            border-radius: 8px;
            padding: 13px 0;
            font-size: 1.08rem;
            font-weight: 600;
            cursor: pointer;
            transition: background 0.2s, color 0.2s;
            margin-top: 10px;
            box-shadow: 0 3px 12px #66a6ff22;
        }
        .login-btn:hover {
            background: linear-gradient(90deg, #a8edea 0%, #fed6e3 100%);
            color: #3d7fa6;
        }
        .error-msg {
            color: #f15858;
            font-size: 0.98rem;
            text-align: center;
            margin-bottom: 13px;
            min-height: 22px;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <div class="logo"></div>
        <div class="lms-title">대학 LMS 로그인</div>
<!--         <form id="loginForm" action="/login" method="post" autocomplete="off" onsubmit="return validateLogin()"> -->
        <form id="loginForm" action="/login" method="post">
            <div class="error-msg" id="errMsg"></div>
            <label for="username">학번/사번</label>
            <input type="text" name="username" id="username" placeholder="ex) 20250001" maxlength="8" />

            <label for="password">비밀번호</label>
            <input type="password" name="password" id="password" placeholder="비밀번호 입력" maxlength="30" />

            <button class="login-btn" type="submit">로그인</button>
        </form>
    </div>

    <script>
        function validateLogin() {
            const userId = document.getElementById("id").value.trim();
            const pwd = document.getElementById("password").value.trim();
            const errMsg = document.getElementById("errMsg");
            errMsg.textContent = "";

            if (userId.length === 0) {
                errMsg.textContent = "아이디를 입력해주세요.";
                document.getElementById("userid").focus();
                return false;
            }
            if (pwd.length === 0) {
                errMsg.textContent = "비밀번호를 입력해주세요.";
                document.getElementById("password").focus();
                return false;
            }
            // 비밀번호 길이(선택)
            if (pwd.length < 6) {
                errMsg.textContent = "비밀번호는 6자 이상이어야 합니다.";
                document.getElementById("password").focus();
                return false;
            }
            return true;
        }
    </script>
</body>
</html>
