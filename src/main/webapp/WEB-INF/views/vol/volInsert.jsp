<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../include/headerSchool.jsp" %>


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
        .btn-submit:hover {
            background-color: #45a049;
        }
        .msg {
            margin-top: 16px;
            text-align: center;
            font-weight: bold;
            color: green;
        }
    </style>

<div class="container">
    <h2>봉사활동 등록</h2>
    <form id="volunteerForm" action="volInsertForm.do" method="post" enctype="multipart/form-data">
        <label for="volName">봉사명</label>
        <input type="text" id="volName" name="volName" maxlength="30" required>

        <label for="volDescription">설명</label>
        <textarea id="volDescription" name="volDescription" maxlength="2000" rows="4" required></textarea>

        <label for="volStartDate">봉사활동 시작일</label>
        <input type="date" id="volStartDate" name="volStartDate" required>

        <label for="volEndDate">봉사활동 종료일</label>
        <input type="date" id="volEndDate" name="volEndDate">

        <label for="volLocation">봉사활동 장소</label>
        <input type="text" id="volLocation" name="volLocation" maxlength="100" required>

        <label for="volRegistrant">등록자 ID</label>
        <input type="number" id="volRegistrant" name="volRegistrant" value="${userId}" readonly>

        <label for="uploadFiles">첨부파일</label>
        <input type="file" id="uploadFiles" name="uploadFiles" multiple accept="*/*">

        <button type="submit" class="btn-submit">등록</button>
    </form>
</div>

