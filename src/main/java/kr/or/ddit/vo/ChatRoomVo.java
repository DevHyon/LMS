package kr.or.ddit.vo;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class ChatRoomVo {
	
	private long roomId;
	private long userId;
	private String lecId;
	private String roomName;
	private Date createdAt;
	
	// 참가자 리스트(학번)
	private List<Long> participants;
	
	// 메시지 목록 리스트에서 메시지 미리보기용
	private String lastMessage;
	private Date lastSentAt;
	
	// 안읽은 카운트 수
	private int unreadCount;

}
