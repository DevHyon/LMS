package kr.or.ddit.service;

import java.util.List;

import kr.or.ddit.vo.ChatMessageVo;
import kr.or.ddit.vo.ChatParticipantVo;
import kr.or.ddit.vo.ChatRoomVo;

public interface ChatService {
	
	// 채팅방 생성
	public ChatRoomVo insertRoom(String lecId, Long userId, String roomName);
	
	// 메시지 저장
	public int insertMessage(ChatMessageVo chatMessageVo);
	
	// 방 정보 조회
	public ChatRoomVo findRoomById(Long roomId);
	
	// 채팅방 메시지 조회
	public List<ChatMessageVo> findMessagesByRoomId(long roomId);

	// 내가 참여한 채팅방 조회(교수용)
	public List<ChatRoomVo> findRoomListProfessor(Long userId);

	// 각 채팅방에 보여줄 마지막 메시지 찾기
	public ChatMessageVo findLastMessage(long roomId);

	// 방 정보 조회(학생용)
	public boolean findRoomByIdStudent(Long userId, Long roomId);

	// 방 이름 가져오기
	public String roomName(Long roomId);

	// 내가 참여한 채팅방 조회(학생용)
	public List<ChatParticipantVo> findRoomListStudent(Long userId);

	// 파라미터 lecId로 채팅방 roomId가 있는지 조회
	public Long findRoomId(String lecId);

	// 파라미터 lecId로 채팅방 roomId가 있는지 조회(교수용)
	public Long findRoomIdProfessor(String lecId);

	// roomId 에 해당 학생이 참여되어있는지 여부
	public boolean thrustStudentByRoomId(Long roomId, Long userId);

	

}
