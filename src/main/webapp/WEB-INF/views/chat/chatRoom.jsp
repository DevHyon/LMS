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
.chat-container {
    max-width: 800px;
    margin: 30px auto;
    background: #fff;
    border-radius: 12px;
    box-shadow: 0 2px 12px rgba(0,0,0,0.1);
    display: flex;
    flex-direction: column;
    height: 600px;
}
.chat-header {
    background: #2d4373;
    color: white;
    padding: 14px;
    font-size: 1.2rem;
    font-weight: bold;
    border-radius: 12px 12px 0 0;
}
.chat-box {
    flex: 1;
    padding: 16px;
    overflow-y: auto;
    background: #f5f7fb;
    display: flex;
    flex-direction: column;
}

.chat-message {
    margin: 6px 0;
    padding: 8px 12px;
    border-radius: 12px;
    max-width: 60%;
    word-break: break-word; /* 긴 단어 줄바꿈 */
    color: black;
}

.chat-message.me {
    background: #d0e8ff;
    align-self: flex-end;   /* 오른쪽 정렬 */
}

.chat-message.other {
    background: #fff;
    border: 1px solid #ddd;
    align-self: flex-start; /* 왼쪽 정렬 */
}

.chat-footer {
    display: flex;
    padding: 10px;
    border-top: 1px solid #ddd;
}
.chat-footer input {
    flex: 1;
    padding: 10px;
    border-radius: 6px;
    border: 1px solid #ccc;
}
.chat-footer button {
    margin-left: 10px;
    padding: 10px 16px;
    background: #2d4373;
    color: white;
    border: none;
    border-radius: 6px;
    cursor: pointer;
}
.chat-footer button:hover {
    background: #1a2b50;
}
</style>

<div class="chat-container">
    <div class="chat-header">
        ${roomName} 채팅방
    </div>
    <div id="chat-box" class="chat-box"></div>
    <div class="chat-footer">
        <input type="text" id="chat-input" placeholder="메시지를 입력하세요..." onkeypress="if(event.keyCode==13) sendMessage();">
        <button onclick="sendMessage()">보내기</button>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/sockjs-client/1.6.1/sockjs.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/stomp.js/2.3.3/stomp.min.js"></script>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<script>
    var stompClient = null;
    var roomId = "${roomId}";   // Controller에서 넘겨준 방 ID
    var userId = "${userId}";   // 현재 로그인 사용자
    var userName = "${userName}"; // 사용자 이름 (표시용)
    
	<c:choose>
	<c:when test="${role eq 'ROLE_PROFESSOR'}">
			var historyUrl = "${pageContext.request.contextPath}/professor/chat/history/";
		</c:when>
		<c:when test="${role eq 'ROLE_STUDENT'}">
			var historyUrl = "${pageContext.request.contextPath}/student/chat/history/";
		</c:when>
	</c:choose>
					  

    function connect() {
        var socket = new SockJS("${pageContext.request.contextPath}/ws");
        stompClient = Stomp.over(socket);

        stompClient.connect({}, function(frame) {
            console.log("✅ Connected: " + frame);

            // 방 구독
            stompClient.subscribe("/topic/room." + roomId, function(message) {
                var msg = JSON.parse(message.body);
                appendMessage(msg);
            });

            // 과거 채팅 내역 불러오기
            fetch(historyUrl + roomId)
                .then(res => res.json())
                .then(data => {
                    data.forEach(m => appendMessage(m));
                });
        }, function(error) {
            console.error("❌ STOMP 연결 에러: ", error);
        });
    }

    function appendMessage(msg) {
        console.log("📩 appendMessage called with:", msg);

        var isMine = (msg.senderId == userId);
        var cssClass = isMine ? "me" : "other";
        var sender = msg.senderName ? msg.senderName : msg.senderId;

        // 👉 JSP EL 충돌 방지를 위해 문자열 결합 사용
        var msgHtml =
            '<div class="chat-message ' + cssClass + '">' +
                '<b>' + sender + '</b><br/>' +
                msg.message +
            '</div>';

        $("#chat-box").append(msgHtml);
        $("#chat-box").scrollTop($("#chat-box")[0].scrollHeight);
    }

    function sendMessage() {
        var content = $("#chat-input").val();
        if (!content) return;

        if (!stompClient || !stompClient.connected) {
            console.error("❌ stompClient 연결 안됨");
            return;
        }

        var msg = {
            roomId: roomId,
            senderId: userId,
            message: content
        };

        stompClient.send("/app/chat.sendMessage", {}, JSON.stringify(msg));
        $("#chat-input").val("");
    }

    document.addEventListener("DOMContentLoaded", function() {
        connect();
    });
</script>

