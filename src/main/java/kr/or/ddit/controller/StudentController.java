package kr.or.ddit.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.security.Principal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletResponse;
import kr.or.ddit.mapper.ChatMapper;
import kr.or.ddit.mapper.FileMapper;
import kr.or.ddit.mapper.LecMapper;
import kr.or.ddit.mapper.SubMapper;
import kr.or.ddit.mapper.UsersMapper;
import kr.or.ddit.service.ChatService;
import kr.or.ddit.service.CourseRegistrationService;
import kr.or.ddit.service.DeptService;
import kr.or.ddit.service.LecService;
import kr.or.ddit.service.SubService;
import kr.or.ddit.service.UsersService;
import kr.or.ddit.service.VolService;
import kr.or.ddit.util.BeanController;
import kr.or.ddit.vo.AttendanceVo;
import kr.or.ddit.vo.ChatMessageVo;
import kr.or.ddit.vo.ChatParticipantVo;
import kr.or.ddit.vo.CourseVo;
import kr.or.ddit.vo.DeptVo;
import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.LecContentVo;
import kr.or.ddit.vo.LecNoticeVo;
import kr.or.ddit.vo.LecVo;
import kr.or.ddit.vo.PagingVo;
import kr.or.ddit.vo.StuProgressVo;
import kr.or.ddit.vo.UsersVo;
import kr.or.ddit.vo.VolApplyVo;
import kr.or.ddit.vo.VolVo;
import lombok.extern.slf4j.Slf4j;

@RequestMapping("/student")
@Slf4j
@Controller
public class StudentController {
	
	@Autowired
	private LecService lecService;
	
	@Autowired
	private UsersService usersService;
	
	@Autowired
	private DeptService deptService;
	
	@Autowired
	private FileMapper fileMapper;
	
	@Autowired
	private BeanController beanController;
	
	@Autowired
	private CourseRegistrationService courseRegistrationService;
	
	@Autowired
	private SubService subService;
	
	@Autowired
	private LecMapper lecMapper;
	
	@Autowired
	private SimpMessagingTemplate messagingTemplate;
	
	@Autowired
	private SubMapper subMapper;
	
	@Autowired
	private ChatService chatService;
	
	@Autowired
	private UsersMapper usersMapper;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private VolService volService;
	
	@Autowired
	private ChatMapper chatMapper;
	
	// StudentController 안의 모든 요청에서 공통으로 쓰이는 것
	@ModelAttribute
	public void commonCode(Model model, Principal principal) {
		Long userId = Long.parseLong(principal.getName());
		log.info("commonCode -> userId : " + userId);
		
		// 권한
		String role = usersService.role(userId);
		log.info("professorController -> commonCode -> role : " + role);
		
		// 파일그룹번호 가져오기
		Long fileGroupNo = usersMapper.getFileGroupNoById(userId);
		log.info("commonCode -> fileGroupNo : " + fileGroupNo);
		
		// header에서 보이는 프로필 때문에 공통코드에 넣음
		// fileGroupNo로 파일 상세 정보 가져오기
		FileDetailVo profileFile = fileMapper.getFileDetailByNo(fileGroupNo);
		log.info("commonCode -> profileFile : " + profileFile);
		
		model.addAttribute("role", role);
		model.addAttribute("userId", userId);
		model.addAttribute("profileFile", profileFile);
	}
	
	@GetMapping("/main")
	public String main(@RequestParam(defaultValue="TASKING") String enrStatus, 
					@RequestParam(defaultValue="1") int page,
					@RequestParam Map<String, Object> param, Model model, Principal principal) {
		
		// 사용자 정보 가져오기
		String userIdStr = principal.getName();
		Long userId = Long.parseLong(userIdStr);
		
		// 전체 데이터 수 조회
		int totalCnt = courseRegistrationService.taskingLectureCnt(Map.of(
			"userId", userId,
			"enrStatus", enrStatus
		));
		log.info("main -> totalCnt : " + totalCnt);
		
		// PagingVo 공용 사용
		PagingVo paging = new PagingVo(page, totalCnt);
		log.info("main -> paging : " + paging);
		
		// 3. 검색/파라미터와 startRow/endRow 추가
		int startRow = paging.getStartRow();
		int endRow = paging.getEndRow();
		log.info("main -> startRow : " + startRow);
		log.info("main -> endRow : " + endRow);
		
		param.put("userId", userId);
		param.put("enrStatus", enrStatus);
		param.put("startRow", startRow);
		param.put("endRow", endRow);
		
		// 수강현황 강의 가져오기 + 페이징 추가
		List<CourseVo> courseList = courseRegistrationService.findByStatusPaged(param);
		log.info("student -> main -> courseList : " + courseList);
		
		
		model.addAttribute("courseList", courseList);
		model.addAttribute("enrStatus", enrStatus);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		
		return "main/mainStudent";
	}
	
	// 마이페이지
	@GetMapping("/mypage")
	public String mypage(Model model, Principal principal) {
		
		Long userId = Long.parseLong(principal.getName());
		
		// 유저 이름 가져오기
		String userName = usersMapper.getUserName(userId);
		
		model.addAttribute("userName", userName);
		
		
		
		return "my/mypage";
	}
	
	// 마이페이지 - 프로필 이미지 변경
	@PostMapping("/mypage/updateProfileImage")
	public String updateProfileImage(@ModelAttribute UsersVo usersVo) {
		
		log.info("mypage -> updateProfileImage -> usersVo : " + usersVo);
		
		Long userId = usersVo.getUserId();
		log.info("mypage -> updateProfileImage -> userId : " + userId);
		
		// 마이페이지 이미지 업로드 파일처리
		int result = usersService.mypageFile(usersVo);
		log.info("updateProfileImage -> result : " + result);
		
		return "redirect:/student/mypage";
		
	}
	
	// 프로필 이미지 출력
	@GetMapping("/profileImage")
	@ResponseBody
	public ResponseEntity<Resource> showProfileImage(@RequestParam("fileGroupNo") long fileGroupNo) throws IOException {
	    FileDetailVo file = fileMapper.getFileDetailByNo(fileGroupNo); // fileId로 단건 조회
	    log.info("showProfileImage->fileGroupNo : " + fileGroupNo);
	    
	    // 물리 경로
	    File imgFile = new File(beanController.getUploadFolder() + file.getFileSaveLocation());
	    if (!imgFile.exists()) {
	    	log.info("showProfileImage->false");
	        return ResponseEntity.notFound().build();
	    }

	    log.info("showProfileImage->true");
	    
	    Resource resource = new InputStreamResource(new FileInputStream(imgFile));

	    return ResponseEntity.ok()
	            .contentType(MediaType.parseMediaType(file.getFileMime()))
	            .body(resource);
	}
	
	// 현재 비번 검증
	@PostMapping("/mypage/checkPassword")
	@ResponseBody
	public Map<String, Object> checkPassword(@RequestParam String currentPw, Principal principal) {
		
		Map<String, Object> result = new HashMap<>();
		
		Long userId = Long.parseLong(principal.getName());
		
		// DB에 저장된 pw 가져오기
		String dbPw = usersMapper.getPasswordByUserId(userId);
		log.info("student -> checkPassword -> dbPw : " + dbPw);
		
		// 입력한 pw 와 dbPw 비교
		boolean match = passwordEncoder.matches(currentPw, dbPw);
		log.info("student -> checkPassword -> match : " + match);
		
		result.put("success", match);
		
		return result;
		
	}
	
	// 새 비번 변경
	@PostMapping("/mypage/updatePassword")
	public String updatePassword(@RequestParam String currentPw, @RequestParam String newPw, 
								@RequestParam String confirmPw, @RequestParam Long userId,
								RedirectAttributes redirectAttributes) {
		
		log.info("student -> updatePassword -> currentPw : " + currentPw);
		log.info("student -> updatePassword -> newPw : " + newPw);
		log.info("student -> updatePassword -> confirmPw : " + confirmPw);
		log.info("student -> updatePassword -> userId : " + userId);
		
		String dbPw = usersMapper.getPasswordByUserId(userId);
		
		// 현재 비번 확인
		if (!passwordEncoder.matches(currentPw, dbPw)) {
			redirectAttributes.addFlashAttribute("msg", "현재 비밀번호가 일치하지 않습니다.");
            return "redirect:/mypage";
        }
		
		// 새 비밀번호 확인
        if (!newPw.equals(confirmPw)) {
        	redirectAttributes.addFlashAttribute("msg", "새 비밀번호가 일치하지 않습니다.");
            return "redirect:/student/mypage";
        }
		
        // 비번 업데이트
        String encPw = passwordEncoder.encode(newPw);
        Map<String, Object> param = new HashMap<>();
        param.put("userId", userId);
        param.put("userPassword", encPw);
        
        int result = usersMapper.updatePassword(param);
        log.info("비번 업데이트 결과 -> result : " + result);
		
        redirectAttributes.addFlashAttribute("msg", "비밀번호가 성공적으로 변경되었습니다.");
		
		return "redirect:/student/mypage";
		
	}
	
	//강의 상세 화면
	@GetMapping("/myLectureDetail")
	public String myLectureDetail(@RequestParam String lecId, @RequestParam Long userId, Model model) {
		
		// 과목 상세 정보 가져오기
		CourseVo detail = courseRegistrationService.myLectureDetailProfessor(lecId);
		log.info("myLectureDetail -> detail : " + detail);
		
		// lecId를 이용하여 공지사항의 시간표 가져오기
		String schedule = lecService.schedule(lecId);
		log.info("myLectureDetail -> schedule : " + schedule);
		
		// lecId를 이용하여 교수 이름 가져오기
		String professorName = lecService.professorName(lecId);
		log.info("myLectureDetail -> professorName : " + professorName);
		
		// lecId를 이용하여 공지사항의 과목 이름 가져오기
		String subName = subService.subName(lecId);
		log.info("myLectureDetail -> subName : " + subName);
		
		// 콘텐츠 전체 리스트 가져오기
		List<LecContentVo> weekItems = lecService.getLectureContents(lecId);
		
		// 강의에 학생이 초대되어 있는지?
		// lecId로 roomId 가져오자
		Long roomId = chatMapper.getRoomIdByLecId(lecId);
		
		// 메시지
		if(roomId != null) {
			// roomId 에 해당 학생이 참여되어있는지 여부
			boolean tf = chatService.thrustStudentByRoomId(roomId, userId);
			
			model.addAttribute("tf", tf);
			model.addAttribute("roomId", roomId);
			
		}
		
		model.addAttribute("weekItems", weekItems);
		model.addAttribute("detail", detail);
		model.addAttribute("professorName", professorName);
		model.addAttribute("schedule", schedule);
		model.addAttribute("subName", subName);
		
		
		return "myLecture/myLectureDetail";
	}
	
	// 주차별 동영상 상세 화면
	@GetMapping("/myLectureDetail/videoDetail")
	public String videoDetail(@RequestParam String lecId, @RequestParam Long contentId, Model model, Principal principal) {
		
		log.info("myLectureDetail -> videoDetail -> lecId : " + lecId);
		log.info("myLectureDetail -> videoDetail -> contentId : " + contentId);
		
		Long userId = Long.parseLong(principal.getName());
		
		StuProgressVo stuProgressVo = new StuProgressVo();
		stuProgressVo.setUserId(userId);
		
		// 진도율 가져오기
		Integer proProgress = lecMapper.getproProgessed(contentId, userId);
		if(proProgress == null) proProgress = 0;
		
		// 주차별 동영상 상세 정보 가져오기
		LecContentVo video = lecService.getVideoDetail(lecId, contentId);
		
		// 동영상 저장 실제 경로 가져오기
		Long fileGroupNo = video.getFileGroupNo();
		FileDetailVo file = fileMapper.videoDetailFile(fileGroupNo);
		
		String fileSaveLocation = file.getFileSaveLocation();
		
		// JSP 에는 물리 경로 말고 , Controller URL을 넘김
		String videoUrl = "/file/video" + fileSaveLocation;
		
		model.addAttribute("video", video);
		model.addAttribute("videoUrl", videoUrl);
		model.addAttribute("proProgress", proProgress);
		
		// 권한 체크로 교수 목록으로 갈때 (canEdit)
		model.addAttribute("userId", userId);
		
		return "myLecture/videoDetail";
	}
	
	@PostMapping("/progress/save")
	@ResponseBody
	public ResponseEntity<Void> saveProgress(@RequestBody StuProgressVo stuProgressVo, Principal principal) {
		
		log.info("studentController -> saveProgress -> stuProgressVo : " + stuProgressVo);
		
        Long userId = Long.parseLong(principal.getName());
        stuProgressVo.setUserId(userId);
        
        // 기존 DB 값 확인
        StuProgressVo existing = lecMapper.getproProgess(stuProgressVo);
        
        // 이미 100%면 더 이상 갱신하지 않음
        if(existing != null && existing.getProProgress() == 100) return ResponseEntity.ok().build();
        
        lecService.saveOrUpdate(stuProgressVo);
        
        return ResponseEntity.ok().build();
    }
	
	@PostMapping("/attendance/check")
	@ResponseBody
	public Map<String, Object> checkAttendance(@RequestBody AttendanceVo attendanceVo, Principal principal) {
		
		Map<String, Object> map = new HashMap<>();
		
		log.info("checkAttendance -> attendanceVo : " + attendanceVo);
		
		Long userId = Long.parseLong(principal.getName());
		attendanceVo.setUserId(userId);
		
		// 서비스에서 중복 체크 후 insert
		boolean result = lecService.checkAttendance(attendanceVo);
		log.info("checkAttendance -> result : " + result);
		
		// 학생에게 알림 보여줄 과목이름, 주차, content_type 가져오기
		String lecId = attendanceVo.getLecId();
		Long contentId = attendanceVo.getContentId();
		
		// 과목 가져오기
		String subName = subMapper.getSubName(userId, lecId);
		log.info("attendance -> check -> subName : " + subName);
		
		// 주차 번호 가져오기(weekNo)
		int weekNo = lecMapper.getWeekNo(lecId, contentId);
		log.info("attendance -> check -> weekNo : " + weekNo);
		
		
		if(result) {
			String msg = "(과목 : " + subName + ") " + weekNo + "주차 출석이 체크되었습니다 ✅";
			log.info("attendance -> check -> msg : " + msg);
	        messagingTemplate.convertAndSend("/topic/attendance/" + userId, msg);
		}
		
		
		map.put("success", result);
		
		return map;
	}
	
	// 강의 별 공지사항
	@GetMapping("/myLectureDetail/notice")
	public String notice(@RequestParam String lecId, Principal principal, Model model,
						@RequestParam(value="page", required=false, defaultValue="1") int page,
						@RequestParam Map<String, Object> param, 
						@RequestParam(required = false) String lecTitle) {
		
		log.info("myLectureDetailNotice -> lecId : " + lecId);
		
		// 강의 홈으로 돌아갈 때 enrUserId 필요
		Long userId = Long.parseLong(principal.getName());
		
		// 1. 전체 데이터 수 조회
		int totalCnt = lecService.lecNoticeCount();
		
		// 2. PagingVo 공용 사용
		PagingVo paging = new PagingVo(page, totalCnt);
		
		// 3. 검색/파라미터와 startRow/endRow 추가
		param.put("startRow", paging.getStartRow());
		param.put("endRow", paging.getEndRow());
		param.put("lecId", lecId);
		param.put("lecTitle", lecTitle);
		
		// 강의별 공지사항 목록 가져오기
		List<LecNoticeVo> noticeList = lecService.noticeList(param);
		log.info("notice -> noticeList : " + noticeList);
		
		// lecId를 이용하여 공지사항의 과목 이름 가져오기
		String subName = subService.subName(lecId);
		log.info("myLectureDetailNotice -> subName : " + subName);
		
		// lecId를 이용하여 공지사항의 시간표 가져오기
		String schedule = lecService.schedule(lecId);
		log.info("myLectureDetailNotice -> schedule : " + schedule);
		
		
		model.addAttribute("userId", userId);
		model.addAttribute("subName", subName);
		model.addAttribute("schedule", schedule);
		model.addAttribute("noticeList", noticeList);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		
		
		return "myLecture/notice";
	}
	
	// 강의별 공지사항 상세화면
	@GetMapping("/myLectureDetail/notice/noticeDetail")
	public String noticeDetail(@RequestParam String lecId,
								@RequestParam Long lecNoticeNo, Model model, Principal principal) {
		
		Long userId = Long.parseLong(principal.getName());
		
		
		// 게시글 상세 정보 가져오기
		LecNoticeVo notice = lecService.noticeDetail(lecId, lecNoticeNo);
		log.info("noticeDetail -> notice : " + notice);
		
		Long fileGroupNo = notice.getFileGroupNo();
		log.info("noticeDetail -> fileGroupNo : " + fileGroupNo);
		
		if(fileGroupNo != null) {
			// 등록된 파일 가져오기
			List<FileDetailVo> fileList = new ArrayList<>();
			fileList = lecService.fileList(fileGroupNo);
			log.info("noticeDetail -> fileList : " + fileList);
			
			// fileGroupNo 필요(다운로드를 위해 넘겨줘야함)
			model.addAttribute("fileList", fileList);
			model.addAttribute("fileGroupNo", fileGroupNo);
		}
		
		model.addAttribute("notice", notice);
		
		
		return "myLecture/noticeDetail";
	}
	
	// 수강신청 목록
	@GetMapping("/courseRegistrationList.do")
	public String courseRegistrationList(Model model, Principal principal) {		
		
		// 초기 전체 과목 리스트
		List<LecVo> subjectList = lecService.lectureListAll();
		log.info("courseRegistrationList -> subjectList : " + subjectList);
		
		Long userId = Long.parseLong(principal.getName());
		
		// userId를 통해 사용자 정보 가져오기
		UsersVo student = usersService.findByUserId(userId);
		log.info("courseRegistrationList -> student : " + student);
		
		// 학과 전체 리스트 가져오기
		List<DeptVo> deptList = deptService.getSubjectTypes();
		log.info("courseRegistrationList -> deptList : " + deptList);
		
		model.addAttribute("deptList", deptList);
		model.addAttribute("subjectList", subjectList);
		model.addAttribute("student", student);
		
		return "courseRegistration/courseRegistrationList";
	}
	
	// 수강신청 버튼 클릭 시
	@PostMapping("/courseRegistrationFormInsert.do")
	public String courseRegistrationFormInsert(@RequestParam("codes") String codesCsv, @RequestParam("lecIds") String lecIdCsv, Principal principal) {
		
		log.info("courseRegistrationFormInsert -> codesCsv " + codesCsv);	// DS,CN,OS
		log.info("courseRegistrationFormInsert -> lecIdCsv " + lecIdCsv);	// 1,2,3
		
		// 로그인 사용자 식별
		String userIdStr = principal.getName();
		Long userId = Long.parseLong(userIdStr);
		
		// 현재 학기 문자열
		String semester = courseRegistrationService.getCurrentSemester();
		log.info("courseRegistrationFormInsert -> semester " + semester);
		
		List<String> subCodes = Arrays.stream(codesCsv.split(","))
								.map(String::trim)
								.filter(s -> !s.isEmpty())
								.distinct()
								.collect(Collectors.toList());
		
		List<String> lecIds = Arrays.stream(lecIdCsv.split(","))
								.map(String::trim)
								.filter(s -> !s.isEmpty())
								.distinct()
								.collect(Collectors.toList());
		
		int result = courseRegistrationService.courseRegistrationInsert(userId, semester, subCodes, lecIds);
		log.info("courseRegistrationFormInsert -> result " + result);
		
		
		return "redirect:/student/main";
	}
	
	
	// 채팅방 입장
	@GetMapping("/chat/room/{roomId}")
	public String enterRoom(@PathVariable Long roomId, Model model, Principal principal) {
		
		log.info("student -> enterRoom -> roomId : " + roomId);
		
		Long userId = Long.parseLong(principal.getName());
		
		// 1. 방 정보 조회(학생용)
		boolean vo = chatService.findRoomByIdStudent(userId, roomId);
		
		if(vo == false) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "채팅방이 존재하지 않습니다.");
		}
		else {
			String roomName = chatService.roomName(roomId);
			model.addAttribute("roomName", roomName);
		}
		
		String userName = usersService.getUserName(userId);
		
		model.addAttribute("roomId", roomId);
		model.addAttribute("roomId", roomId);
		model.addAttribute("userId", userId);
		model.addAttribute("userName", userName);
		
		return "chat/chatRoom";
	}
	
	// 과거 채팅내역 가져오기
	@GetMapping("/chat/history/{roomId}")
	@ResponseBody
	public List<ChatMessageVo> getChatHistory(@PathVariable Long roomId) {
		
		
		List<ChatMessageVo> messages = chatService.findMessagesByRoomId(roomId);
		
		// 각 메세지에 senderName 채워넣기
		for(ChatMessageVo msg : messages) {
			String senderName = usersService.getUserName(msg.getSenderId());
			msg.setSenderName(senderName);
		}
		
		return messages;
		
	}
	
	// 채팅방 목록 페이지
	@GetMapping("/chat/list")
	public String chatRoomList(Model model, Principal principal) {
		Long userId = Long.parseLong(principal.getName());
		
		// 내가 참여한 채팅방 조회(학생용)
		List<ChatParticipantVo> roomList = chatService.findRoomListStudent(userId);
		
		// 방 이름 가져오기
		for(ChatParticipantVo room : roomList) {
			String roomName = chatService.roomName(room.getRoomId());
			
			room.setRoomName(roomName);
		}
		
		// 각 채팅방에 마지막 메시지(미리보기 용) 넣기
		for(ChatParticipantVo room : roomList) {
			ChatMessageVo lastMsg = chatService.findLastMessage(room.getRoomId());
			if(lastMsg != null) {
				room.setLastMessage(lastMsg.getMessage());
				room.setLastSentAt(lastMsg.getCreatedAt());
				
			}
		}
		
		// 교수인지 권한 체크(header.jsp)
		boolean canEdit = usersService.roleProfessor(userId);
		log.info("student -> cahtRoomList -> canEdit : " + canEdit);
		
		model.addAttribute("roomList", roomList);
		model.addAttribute("canEdit", canEdit);
		
		return "chat/chatRoomList";
	}
	
	// 봉사활동 목록 화면
	@GetMapping("/volList.do")
	public String volList(@RequestParam(value="page", required=false, defaultValue="1") int page,
		    				@RequestParam Map<String, Object> param, Model model, Principal principal) {
		
		// 1. 전체 데이터 수 조회
		int totalCnt = volService.boardCount();
		
		// 2. PagingVo 공용 사용
		PagingVo paging = new PagingVo(page, totalCnt);
		
		// 3. 검색/파라미터와 startRow/endRow 추가
		param.put("startRow", paging.getStartRow());
		param.put("endRow", paging.getEndRow());
		
		// 4. 목록 조회
		List<VolVo> volunteerList = volService.volList(param);
		log.info("volList -> volunteerList : " + volunteerList);
		
		Long userId = Long.parseLong(principal.getName());
		
		
		
		model.addAttribute("volunteerList", volunteerList);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		
		return "vol/volList";
	}
	
	// 봉사활동 상세 화면
	@GetMapping("/volDetail.do")
	public String volDetail(@RequestParam("volId") Long volId, Model model, Principal principal) {
		
		log.info("volDetail -> volId : " + volId);
		// volId 이용해서 상세화면 가는 VolVo 가져오기
		VolVo vol = volService.volDetail(volId);
		log.info("volDetail -> vol : " + vol);
		
		
		Long volFileGroupNo = vol.getVolFileGroupNo();
		log.info("volDetail -> volFileGroupNo : " + volFileGroupNo);
		
		if(volFileGroupNo != null) {
			// 파일첨부 리스트 조회
			List<FileDetailVo> fileList = new ArrayList<>(); 
			fileList = volService.fileList(volFileGroupNo);
			log.info("volDetail -> fileList : " + fileList);
		
			model.addAttribute("fileGroupNo", volFileGroupNo);
			model.addAttribute("fileList", fileList);
		}
		
		Long userId = Long.parseLong(principal.getName());
		
		
		// 신청한 기록이 있는지 검사 있을 시 신청 버튼 안보임
		boolean canApply = lecService.canApplyCheck(userId, volId);
				
		model.addAttribute("vol", vol);
		model.addAttribute("canApply", canApply);
		
		return "vol/volDetail";
	}
	
	@GetMapping("/volApply.do")
	public String volApply(@RequestParam("volId") Long volId, Principal principal) {
		
		log.info("student -> volApply -> volId : " + volId);
		
		Long userId = Long.parseLong(principal.getName());
		
		VolApplyVo volApplyVo = new VolApplyVo();
		volApplyVo.setVolId(volId);
		volApplyVo.setUserId(userId);
		
		// 학생이 봉사 신청
		int result = volService.volApply(volApplyVo);
		log.info("student -> volApply -> 학생 봉사 신청 결과 result : " + result);
		
		
		return "redirect:/student/volList.do";
	}
	
	// 봉사 신청 목록
	@GetMapping("/volApplyList.do")
	public String volApplyList(@RequestParam(value="page", required=false, defaultValue="1") int page,
								@RequestParam Map<String, Object> param, 
								Principal principal, Model model) {
		
		Long userId = Long.parseLong(principal.getName());
		
		// 1. 전체 데이터 수 조회
		int totalCnt = volService.boardCount();
		
		// 2. PagingVo 공용 사용
		PagingVo paging = new PagingVo(page, totalCnt);
		
		// 3. 검색/파라미터와 startRow/endRow 추가
		param.put("startRow", paging.getStartRow());
		param.put("endRow", paging.getEndRow());
		param.put("userId", userId);
		
		
		// 4. 나의 봉사신청 목록 조회
		List<VolApplyVo> volApplyList = volService.volApplyList(param);
		log.info("student -> volApplyList -> volApplyList : " + volApplyList);
		
		
		
		model.addAttribute("volApplyList", volApplyList);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		
		return "vol/volApply";
	}
	
	@PostMapping("/volApplyCancel")
	public String volApplyCancel(@RequestParam("volIds") List<Long> volIds, Principal principal) {
		
		log.info("student -> volApplyCancel -> volIds : " + volIds);
		
		Long userId = Long.parseLong(principal.getName());
		
		// 선택된 volIds에 대한 삭제 수행
		for(Long volId : volIds) {
			volService.cancelApply(userId, volId);
		}
		
		return "redirect:/student/volApplyList.do";
	}
	
	
	
	// 상세페이지 첨부파일 다운로드
	@GetMapping("/downloadFile.do")
	public void downloadFile(@RequestParam("fileId") int fileId, @RequestParam("fileGroupNo") Long fileGroupNo, HttpServletResponse response) throws IOException {
		
		FileDetailVo vo = new FileDetailVo();
		vo.setFileGroupNo(fileGroupNo);
		vo.setFileId(fileId);
		
		// 1. fileId로 파일정보 조회 (예시)
		FileDetailVo file = fileMapper.getFileDetail(vo);
		if (file == null) {
			response.setStatus(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		// 2. 실제 저장된 파일 경로
		File downloadFile = new File("C:\\upload\\" + file.getFileSaveLocation());
		if (!downloadFile.exists()) {
			response.setStatus(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		// 3. 응답헤더 세팅 (다운로드)
		response.setContentType(file.getFileMime());
		response.setContentLengthLong(downloadFile.length());
		// 파일명 인코딩 (한글 파일명 깨짐 방지)
		String encodedFileName = URLEncoder.encode(file.getFileOriginalName(), "UTF-8").replaceAll("\\+", "%20");
		response.setHeader("Content-Disposition", "attachment; filename=\"" + encodedFileName + "\"");

		// 4. 파일 스트림 복사
		try (InputStream in = new FileInputStream(downloadFile); OutputStream out = response.getOutputStream()) {
			byte[] buffer = new byte[4096];
			int bytesRead;
			while ((bytesRead = in.read(buffer)) != -1) {
				out.write(buffer, 0, bytesRead);
			}
			out.flush();
		}
	}

}
