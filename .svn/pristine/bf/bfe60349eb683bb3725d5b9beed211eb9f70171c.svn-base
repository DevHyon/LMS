package kr.or.ddit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import kr.or.ddit.service.ChatService;
import kr.or.ddit.service.UsersService;
import kr.or.ddit.vo.ChatMessageVo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class ChatWebSocketController {
	
	@Autowired
	private UsersService usersService;

	@Autowired
    private SimpMessagingTemplate messagingTemplate;
	
	@Autowired
    private ChatService chatService;

    // 클라이언트 -> 서버
    @MessageMapping("/chat.sendMessage")
    public void sendMessage(ChatMessageVo message) {
        log.info("sendMessage -> {}", message);

        // DB 저장
        chatService.insertMessage(message);
        
        // 사용자 이름 조회
        String userName = usersService.getUserName(message.getSenderId());
        message.setSenderName(userName);

        // 방 구독자들에게 브로드캐스트
        messagingTemplate.convertAndSend(
            "/topic/room." + message.getRoomId(),
            message
        );
    }
}

