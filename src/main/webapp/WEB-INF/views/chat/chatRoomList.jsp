<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:choose>
    <c:when test="${role eq 'ROLE_PROFESSOR'}">
        <jsp:include page="../include/headerProfessor.jsp" />
    </c:when>
    <c:when test="${role eq 'ROLE_STUDENT'}">
        <jsp:include page="../include/headerStudent.jsp" />
    </c:when>
</c:choose>


<style>
.chat-list {
    max-width: 800px;
    margin: 30px auto;
    background: #fff;
    border-radius: 12px;
    box-shadow: 0 2px 12px rgba(0,0,0,0.1);
    padding: 20px;
}
.chat-item {
    display: flex;
    justify-content: space-between;
    padding: 12px 16px;
    border-bottom: 1px solid #eee;
    cursor: pointer;
}
.chat-item:hover {
    background: #f5f7fb;
}
.chat-item-title {
    font-weight: bold;
    font-size: 1.1rem;
}
.chat-item-preview {
    color: #666;
    font-size: 0.9rem;
    margin-top: 4px;
}
.chat-item-time {
    color: #999;
    font-size: 0.8rem;
}
</style>

<div class="chat-list">
    <h2>내 채팅방 목록</h2>
    <c:forEach var="room" items="${roomList}">
        <div class="chat-item" 
        	<c:choose>
                 <c:when test="${role eq 'ROLE_PROFESSOR'}">
                     onclick="location.href='${pageContext.request.contextPath}/professor/chat/room/${room.roomId}'"
                 </c:when>
                 
                 <c:when test="${role eq 'ROLE_STUDENT'}">
                     onclick="location.href='${pageContext.request.contextPath}/student/chat/room/${room.roomId}'"
                 </c:when>
             </c:choose>
        >
        <div>
            <div class="chat-item-title">${room.roomName}</div>
            <div class="chat-item-preview">
                <c:choose>
                    <c:when test="${not empty room.lastMessage}">
                        ${room.lastMessage}
                    </c:when>
                    <c:otherwise>
                        대화 내역이 없습니다.
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
        <div class="chat-item-time">
            <c:if test="${not empty room.lastSentAt}">
                <fmt:formatDate value="${room.lastSentAt}" pattern="MM-dd HH:mm"/>
            </c:if>
        </div>
        </div>
    </c:forEach>
</div>
