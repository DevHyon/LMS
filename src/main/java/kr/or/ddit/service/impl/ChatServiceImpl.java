package kr.or.ddit.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.or.ddit.mapper.ChatMapper;
import kr.or.ddit.mapper.CourseRegistrationMapper;
import kr.or.ddit.service.ChatService;
import kr.or.ddit.vo.ChatMessageVo;
import kr.or.ddit.vo.ChatParticipantVo;
import kr.or.ddit.vo.ChatRoomVo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ChatServiceImpl implements ChatService {
	
	@Autowired
	private ChatMapper chatMapper;
	
	@Autowired
	private CourseRegistrationMapper courseRegistrationMapper;

	@Transactional
	@Override
	public ChatRoomVo insertRoom(String lecId, Long userId, String roomName) {
		
		// 1. 중복 방 체크
		ChatRoomVo existing = chatMapper.vaildationRoomCheck(lecId, userId);
		
		if(existing != null) {
			return existing;
		}
		
		// 2. 방 생성
		ChatRoomVo chatRoomVo = new ChatRoomVo();
		chatRoomVo.setLecId(lecId);
		chatRoomVo.setUserId(userId);
		chatRoomVo.setRoomName(roomName);
		
		int result = this.chatMapper.insertRoom(chatRoomVo);
		log.info("방 생성 결과 -> insertRoom : " + result);
		
		// roomId 찾기
		Long roomId = chatMapper.getRoomById(lecId, userId);
		
		// 3. 교수도 참여자로 추가
		ChatParticipantVo professor = new ChatParticipantVo();
		professor.setRoomId(roomId);
		professor.setUserId(chatRoomVo.getUserId());
		
		int result1 = chatMapper.insertParticipant(professor);
		log.info("교수도 참여자로 추가 -> insertParticipant : " + result1);
		
		// 4. 학생 목록 조회
		List<Long> students = courseRegistrationMapper.findStudentsByLectureId(lecId);
		log.info("학생 목록 조회 -> students : " + students);
		
		// 5. 학생 참여자 추가
		for(Long studentId : students) {
			ChatParticipantVo p = new ChatParticipantVo();
			p.setRoomId(roomId);
			p.setUserId(studentId);
			chatMapper.insertParticipant(p);
		}
		
		chatRoomVo = chatMapper.findRoomById(roomId);
		
		return chatRoomVo;
	}

	@Override
	public int insertMessage(ChatMessageVo chatMessageVo) {
		return this.chatMapper.insertMessage(chatMessageVo);
	}

	@Override
	public ChatRoomVo findRoomById(Long roomId) {
		return this.chatMapper.findRoomById(roomId);
	}

	@Override
	public List<ChatMessageVo> findMessagesByRoomId(long roomId) {
		return this.chatMapper.findMessagesByRoomId(roomId);
	}

	@Override
	public List<ChatRoomVo> findRoomListProfessor(Long userId) {
		return this.chatMapper.findRoomListProfessor(userId);
	}

	@Override
	public ChatMessageVo findLastMessage(long roomId) {
		return this.chatMapper.findLastMessage(roomId);
	}

	@Override
	public boolean findRoomByIdStudent(Long userId, Long roomId) {
		ChatParticipantVo result = this.chatMapper.findRoomByIdStudent(userId, roomId);
		if(result != null) return true;
		
		return false;
	}

	@Override
	public String roomName(Long roomId) {
		return this.chatMapper.roomName(roomId);
	}

	@Override
	public List<ChatParticipantVo> findRoomListStudent(Long userId) {
		return this.chatMapper.findRoomListStudent(userId);
	}

	@Override
	public Long findRoomId(String lecId) {
		return this.chatMapper.findRoomId(lecId);
	}

	@Override
	public Long findRoomIdProfessor(String lecId) {
		return this.chatMapper.findRoomIdProfessor(lecId);
	}

	@Override
	public boolean thrustStudentByRoomId(Long roomId, Long userId) {
		
		Long result = this.chatMapper.thrustStudentByRoomId(roomId, userId);
		
		if(result != null) return true;
		
		return false;
	}



}
