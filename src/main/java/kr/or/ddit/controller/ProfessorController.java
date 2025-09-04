package kr.or.ddit.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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
import kr.or.ddit.mapper.FileMapper;
import kr.or.ddit.mapper.LecMapper;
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
import kr.or.ddit.vo.ChatRoomVo;
import kr.or.ddit.vo.CourseVo;
import kr.or.ddit.vo.DeptVo;
import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.LecContentVo;
import kr.or.ddit.vo.LecNoticeVo;
import kr.or.ddit.vo.LecVo;
import kr.or.ddit.vo.PagingVo;
import kr.or.ddit.vo.ScheduleVo;
import kr.or.ddit.vo.StuProgressVo;
import kr.or.ddit.vo.StudentMangeVo;
import kr.or.ddit.vo.StudentProgressVo;
import kr.or.ddit.vo.UsersVo;
import lombok.extern.slf4j.Slf4j;

@RequestMapping("/professor")
@Slf4j
@Controller
public class ProfessorController {
	
	@Autowired
	private CourseRegistrationService courseRegistrationService;
	
	@Autowired
	private LecService lecService;
	
	@Autowired
	private LecMapper lecMapper;
	
	@Autowired
	private UsersService usersService;
	
	@Autowired
	private SubService subService;
	
	@Autowired
	private FileMapper fileMapper;
	
	@Autowired
	private BeanController beanController;
	
	@Autowired
	private ChatService chatService;
	
	@Autowired
	private DeptService deptService;
	
	@Autowired
	private VolService volService;
	
	@Autowired
	private UsersMapper usersMapper;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	// ProfessorController 안의 모든 요청에서 공통으로 사용되는거 적기 
	@ModelAttribute
	public void commonCode(Model model, Principal principal) {
		
		Long userId = Long.parseLong(principal.getName());
		
		// 권한(String)
		String role = usersService.role(userId);
		log.info("professorController -> commonCode -> role : " + role);
		
		
		// 파일그룹번호 가져오기(파일처리)
		Long fileGroupNo = usersMapper.getFileGroupNoById(userId);
		
		// 헤더 프로필 상시 보여주기 위함
		FileDetailVo profileFile = fileMapper.getFileDetailByNo(fileGroupNo);
		
		
		model.addAttribute("role", role);
		model.addAttribute("userId", userId);
		model.addAttribute("profileFile", profileFile);
	}
	
	
	@GetMapping("/main")
	public String main(@RequestParam(defaultValue="TASKING") String enrStatus, 
			@RequestParam(defaultValue="1") int page,
			@RequestParam Map<String, Object> param, Model model, Principal principal) {
		
		// 사용자 정보 가져오기
		Long userId = Long.parseLong(principal.getName());
		
		// 전체 데이터 수 조회
		int totalCnt = courseRegistrationService.taskingLectureProfessorCnt(Map.of(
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
		
		// 수강현황 강의 가져오기 + 페이징 추가(교수용)
		List<CourseVo> courseList = courseRegistrationService.findByStatusPagedProfessor(param);
		log.info("professor -> main -> courseList : " + courseList);
		
		
		model.addAttribute("courseList", courseList);
		model.addAttribute("enrStatus", enrStatus);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		model.addAttribute("userId", userId);
		
		return "main/mainProfessor";
		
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
		
		return "redirect:/professor/mypage";
		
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
		log.info("professor -> checkPassword -> dbPw : " + dbPw);
		
		// 입력한 pw 와 dbPw 비교
		boolean match = passwordEncoder.matches(currentPw, dbPw);
		log.info("professor -> checkPassword -> match : " + match);
		
		result.put("success", match);
		
		return result;
		
	}
	
	// 새 비번 변경
	@PostMapping("/mypage/updatePassword")
	public String updatePassword(@RequestParam String currentPw, @RequestParam String newPw, 
								@RequestParam String confirmPw, @RequestParam Long userId,
								RedirectAttributes redirectAttributes) {
		
		log.info("professor -> updatePassword -> currentPw : " + currentPw);
		log.info("professor -> updatePassword -> newPw : " + newPw);
		log.info("professor -> updatePassword -> confirmPw : " + confirmPw);
		log.info("professor -> updatePassword -> userId : " + userId);
		
		String dbPw = usersMapper.getPasswordByUserId(userId);
		
		// 현재 비번 확인
		if (!passwordEncoder.matches(currentPw, dbPw)) {
			redirectAttributes.addFlashAttribute("msg", "현재 비밀번호가 일치하지 않습니다.");
            return "redirect:/mypage"; // 에러 메시지 전달해서 모달 다시 열어도 됨
        }
		
		// 새 비밀번호 확인
        if (!newPw.equals(confirmPw)) {
        	redirectAttributes.addFlashAttribute("msg", "새 비밀번호가 일치하지 않습니다.");
            return "redirect:/professor/mypage";
        }
		
        // 비번 업데이트
        String encPw = passwordEncoder.encode(newPw);
        Map<String, Object> param = new HashMap<>();
        param.put("userId", userId);
        param.put("userPassword", encPw);
        
        int result = usersMapper.updatePassword(param);
        log.info("비번 업데이트 결과 -> result : " + result);
		
        redirectAttributes.addFlashAttribute("msg", "비밀번호가 성공적으로 변경되었습니다.");
		
		return "redirect:/professor/mypage";
		
	}
	
	
	// 학생 관리 페이지
	@GetMapping("/studentManage.do")
	public String studentManage(@RequestParam(required = false) String lecId, Model model, Principal principal) {
		
		log.info("studentManage -> lecId : " + lecId);
		
		Long userId = Long.parseLong(principal.getName());
		
		// 강의 리스트 (교수 본인이 담당한 강의) - subName 가져오기
		List<StudentMangeVo> subList = lecService.getLectureListByProfessor(userId);
		log.info("studentManage -> subList : " + subList);
		
		
		if(lecId != null && !lecId.isEmpty()) {
			List<StudentProgressVo> studentList = lecService.studentProgress(lecId);
			log.info("studentManage -> studentList : " + studentList);
			
			model.addAttribute("studentList", studentList);
		}
		
		
		model.addAttribute("subList", subList);
		
		return "manage/studentManage";
	}
	

	// 강의 목록 화면
	@GetMapping("/lectureList.do")
	public String lectureList(Model model, Principal principal, @RequestParam(value="page", required=false, defaultValue="1") int page,
			@RequestParam Map<String, Object> param) {
		
		// 1. 전체 데이터 수 조회
		int totalCnt = volService.boardCount();
		
		// 2. PagingVo 공용 사용
		PagingVo paging = new PagingVo(page, totalCnt);
		
		// 3. 검색/파라미터와 startRow/endRow 추가
		param.put("startRow", paging.getStartRow());
		param.put("endRow", paging.getEndRow());
		
		List<LecVo> lectureList = lecService.lectureList(param);
		log.info("lectureList -> lectureList : " + lectureList);
		
		model.addAttribute("lectureList", lectureList);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		
		return "lecture/lectureList";
	}
	
	// 강의 등록 화면
	@GetMapping("/lectureInsert.do")
	public String lectureInsert(Model model, Principal principal) {
		
		// 등록자 ID 가져오기
		String userIdStr = principal.getName();
		long userId = Long.parseLong(userIdStr);
		log.info("lectureInsert -> userId : " + userId);
		
		// 모든 학과와, 그 학과에 속한 모든 과목 조회
		List<DeptVo> getDeptWithSubjects = deptService.getDeptWithSubjects();
		log.info("getDeptWithSubjects : " + getDeptWithSubjects);
		
		// 전공 시간표 가져오기
		List<ScheduleVo> majorList = lecService.majorList();
		log.info("majorList : " + majorList);
		
		// 교양 시간표 가져오기
		List<ScheduleVo> cultureList = lecService.cultureList();
		log.info("cultureList : " + cultureList);
		
		model.addAttribute("deptList", getDeptWithSubjects);
		model.addAttribute("majorList", majorList);
		model.addAttribute("cultureList", cultureList);
		model.addAttribute("userId", userId);
		
		return "lecture/lectureInsert";
	}
	
	// 강의 등록
	@PostMapping("/lectureInsertForm.do")
	public String lectureInsertForm(
			@ModelAttribute LecVo lecVo
			) {
		
		log.info("lectureInsertForm -> lecVo : " + lecVo);
		
		int result = lecService.lecFile(lecVo);
		log.info("lectureInsertForm -> result : " + result);
		
		return "redirect:/professor/lectureList.do";
	}
	
	// 강의 상세 화면
	@GetMapping("/myLectureDetail")
	public String myLectureDetail(@RequestParam String lecId, @RequestParam Long userId, Model model) {
		
		log.info("professor -> myLectureDetail -> lecId : " + lecId);
		log.info("professor -> myLectureDetail -> userId : " + userId);
		
		// 과목 상세 정보 가져오기
		CourseVo detail = courseRegistrationService.myLectureDetailProfessor(lecId);
		log.info("myLectureDetail -> detail : " + detail);
		
		// lecId를 이용하여 공지사항의 시간표 가져오기
		String schedule = lecService.schedule(lecId);
		log.info("myLectureDetailNotice -> schedule : " + schedule);
		
		// lecId를 이용하여 교수 이름 가져오기
		String professorName = lecService.professorName(lecId);
		log.info("myLectureDetailNotice -> professorName : " + professorName);
		
		// lecId를 이용하여 공지사항의 과목 이름 가져오기
		String subName = subService.subName(lecId);
		log.info("myLectureDetailNotice -> subName : " + subName);
		
		// 콘텐츠 전체 리스트 가져오기
		List<LecContentVo> weekItems = lecService.getLectureContents(lecId);
		
		// 채팅방 생성했으면 채팅방 입장 버튼 - roomId로 여부 찾기
		Long roomId = chatService.findRoomIdProfessor(lecId);
		
		if(roomId != null) {
			model.addAttribute("roomId", roomId);
		}
		
		
		model.addAttribute("weekItems", weekItems);
		
		model.addAttribute("detail", detail);
		model.addAttribute("professorName", professorName);
		model.addAttribute("schedule", schedule);
		model.addAttribute("subName", subName);
		model.addAttribute("userId", userId);
		
		return "myLecture/myLectureDetail";
	}
	
	// 주차별 동영상 상세 화면
	@GetMapping("/myLectureDetail/videoDetail")
	public String videoDetail(@RequestParam String lecId, @RequestParam Long contentId, Model model, Principal principal) {
		
		log.info("myLectureDetail -> videoDetail -> lecId : " + lecId);
		log.info("myLectureDetail -> videoDetail -> contentId : " + contentId);
		
		Long userId = Long.parseLong(principal.getName());
		
		// 진도율 가져오기
		StuProgressVo stuProgressVo = new StuProgressVo();
		stuProgressVo.setUserId(userId);
		
		int proProgress = lecMapper.getproProgessed(contentId, userId);
		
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
		
		log.info("checkAttendance -> attendanceVo : " + attendanceVo);
		
		Long userId = Long.parseLong(principal.getName());
		attendanceVo.setUserId(userId);
		
		// 서비스에서 중복 체크 후 insert
		boolean result = lecService.checkAttendance(attendanceVo);
		
		Map<String, Object> map = new HashMap<>();
		map.put("success", result);
		
		return map;
	}
	
	// 강의 별 공지사항
	@GetMapping("/myLectureDetail/notice")
	public String notice(@RequestParam String lecId, Principal principal, Model model, 
						@RequestParam(value="page", required=false, defaultValue="1") int page,
						@RequestParam Map<String, Object> param, 
						@RequestParam(required = false) String lecTitle) {
		log.info("notice -> lecId : " + lecId);
		log.info("notice -> lecTitle : " + lecTitle);
		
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
		log.info("notice -> subName : " + subName);
		
		// lecId를 이용하여 공지사항의 시간표 가져오기
		String schedule = lecService.schedule(lecId);
		log.info("notice -> schedule : " + schedule);
		
		
		model.addAttribute("userId", userId);
		model.addAttribute("subName", subName);
		model.addAttribute("schedule", schedule);
		model.addAttribute("noticeList", noticeList);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		
		return "myLecture/notice";
	}
	
	// 강의 별 공지사항 등록화면
	@GetMapping("/myLectureDetail/notice/noticeInsert")
	public String noticeInsert(@RequestParam("lecId") String lecId, Principal principal, Model model) {
		
		log.info("noticeInsert -> lecId : " + lecId);
		Long userId = Long.parseLong(principal.getName());
		
		model.addAttribute("lecId", lecId);
		model.addAttribute("userId", userId);
		
		return "myLecture/noticeInsert";
	}
	
	// 강의 별 공지사항 등록
	@PostMapping("/myLectureDetail/notice/noticeInsertForm")
	public String noticeInsertForm(@ModelAttribute LecNoticeVo lecNoticeVo) {
		
		String lecId = lecNoticeVo.getLecId();
		
		log.info("noticeInsertForm -> lecNoticeVo : " + lecNoticeVo);
		
		int result = lecService.lecNoticeFile(lecNoticeVo);
		log.info("noticeInsertForm -> result : " + result);
		
		
		return "redirect:/professor/myLectureDetail/notice?lecId=" + lecId;
		
	}
	
	// 강의 별 공지사항 상세화면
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
	
	// 공지사항 수정화면
	@GetMapping("/myLectureDetail/notice/noticeUpdate")
	public String noticeUpdate(@RequestParam String lecId, @RequestParam Long lecNoticeNo, Model model) {
		
		log.info("noticeUpdate -> lecId : " + lecId);
		log.info("noticeUpdate -> lecNoticeNo : " + lecNoticeNo);
		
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
		
		model.addAttribute("lecId", lecId);
		model.addAttribute("lecNoticeNo", lecNoticeNo);
		model.addAttribute("notice", notice);
		
		return "myLecture/noticeUpdate";
	}
	
	@PostMapping("/myLectureDetail/notice/noticeUpdateForm")
	public String noticeUpdateForm(@ModelAttribute LecNoticeVo lecNoticeVo) {
		
		log.info("noticeUpdate -> lecNoticeVo : " + lecNoticeVo);
		
		// 파일처리 및 강의별 공지사항 수정 처리
		int result = lecService.lecNoticeFileUpdate(lecNoticeVo);
		log.info("volInsertForm -> result : " + result);
		
		long lecNoticeNo = lecNoticeVo.getLecNoticeNo();
		String lecId = lecNoticeVo.getLecId();
		
		return "redirect:/professor/myLectureDetail/notice/noticeDetail?lecId=" + lecId + "&lecNoticeNo=" + lecNoticeNo;
	}
	
	
	// 강의별 공지사항 첨부파일 삭제
	@ResponseBody
	@PostMapping("/myLectureDetail/notice/noticeUpdate/fileDelete")
	public Map<String, Object> fileDelete(@RequestParam int fileId, @RequestParam long fileGroupNo) {
		Map<String, Object> result = new HashMap<>();
		FileDetailVo vo = new FileDetailVo();
	    vo.setFileId(fileId);
	    vo.setFileGroupNo(fileGroupNo);
	    try {
	        // 파일 DB에서 삭제 + 실제 파일도 삭제
	        boolean deleted = lecService.deleteFileById(vo);
	        result.put("success", deleted);
	    } catch(Exception e) {
	        result.put("success", false);
	        result.put("msg", "삭제 실패");
	    }
	    return result;
	}
	
	// 강의별 공지사항 fileGroupNO 삭제
	@ResponseBody
	@PostMapping("/myLectureDetail/notice/noticeUpdate/fileGroupNoDelete")
	public Map<String, Object> fileGroupNoDelete(@RequestParam int fileId, @RequestParam long fileGroupNo) {
		Map<String, Object> result = new HashMap<>();
		try {
			int cnt = lecService.fileGroupNoCount(fileGroupNo);
			log.info("deleteFileGroupNo -> cnt : " + cnt);
			
			// cnt가 0이면 fileGroupNo 삭제하기
			if(cnt < 1) {
				boolean deleted = lecService.deleteFileGroupNo(fileGroupNo);
				result.put("success", deleted);
			}
			result.put("success", true);
		} catch(Exception e) {
			result.put("success", false);
			result.put("msg", "fileGroupNo 삭제 실패");
		}
		return result;
	}
	
	// 강의 주차별 동영상 등록 화면
	@GetMapping("/myLectureDetail/videoInsert")
	public String videoInsert(@RequestParam String lecId, @RequestParam int weekNo, Model model, Principal principal) {
		
		log.info("myLectureDetail -> videoInsert -> lecId : " + lecId);
		log.info("myLectureDetail -> videoInsert -> weekNo : " + weekNo);
		
		// 목록으로 돌아가기 위한 userId + lecId 필요
		Long userId = Long.parseLong(principal.getName());
		
		// 동영상 강의 등록에 제목에 보여줄 과목이름 (과목이름 + 주차 + 동영상 강의 등록)
		String subName = subService.subName(lecId);
		
		// content_type video or assignment
		String contentType = "video";
		
		
		model.addAttribute("subName", subName);
		model.addAttribute("weekNo", weekNo);
		model.addAttribute("userId", userId);
		model.addAttribute("lecId", lecId);
		model.addAttribute("contentType", contentType);
		
		return "myLecture/videoInsert";
	}
	
	// 강의 주차별 동영상 등록
	@PostMapping("/myLectureDetail/videoInsertForm")
	public String videoInsertForm(@ModelAttribute LecContentVo lecContentVo, Principal principal) {
		
		log.info("myLectureDetail -> videoInsertForm -> lecContentVo : " + lecContentVo);
		
		String lecId = lecContentVo.getLecId();
		Long userId = Long.parseLong(principal.getName());
		
		// 주차별 동영상 파일 처리 및 주차별 동영상 등록
		int result = lecService.lecContentFile(lecContentVo);
		log.info("videoInsertForm -> result : " + result);
		
		
		return "redirect:/professor/myLectureDetail?lecId=" + lecId + "&userId=" + userId;
	}
	
	// 강의 주차별 과제 등록 화면
	@GetMapping("/myLectureDetail/assignmentInsert")
	public String assignmentInsert(@RequestParam String lecId, @RequestParam int weekNo,
									Principal principal, Model model) {
		
		log.info("myLectureDetail -> assignmentInsert -> lecId : " + lecId);
		log.info("myLectureDetail -> assignmentInsert -> weekNo : " + weekNo);
		
		// 목록으로 돌아가기 위한 userId + lecId 필요
		Long userId = Long.parseLong(principal.getName());
		
		// 동영상 강의 등록에 제목에 보여줄 과목이름 (과목이름 + 주차 + 동영상 강의 등록)
		String subName = subService.subName(lecId);
		
		// content_type = assignment
		String contentType = "assignment";
		
		model.addAttribute("subName", subName);
		model.addAttribute("weekNo", weekNo);
		model.addAttribute("userId", userId);
		model.addAttribute("lecId", lecId);
		model.addAttribute("contentType", contentType);
		
		return "myLecture/assignmentInsert";
	}
	
	// 강의 주차별 과제 등록
	@PostMapping("/myLectureDetail/assignmentInsertForm")
	public String assignmentInsertForm(@ModelAttribute LecContentVo lecContentVo, Principal principal) {
		
		log.info("myLectureDetail -> assignmentInsertForm -> lecContentVo : " + lecContentVo);
		
		String lecId = lecContentVo.getLecId();
		Long userId = Long.parseLong(principal.getName());
		
		// 주차별 동영상 파일 처리 및 주차별 동영상 등록
		int result = lecService.lecContentFile(lecContentVo);
		log.info("videoInsertForm -> result : " + result);
		
		
		return "redirect:/professor/myLectureDetail?lecId=" + lecId + "&userId=" + userId;
	}
	
	
	
	// 채팅방 생성
	@PostMapping("/chat/createChatRoom")
	@ResponseBody
	public ResponseEntity<ChatRoomVo> createChatRoom(@RequestBody ChatRoomVo chatRoomVo) {
		
		log.info("createChatRoom -> chatRoomVo : " + chatRoomVo);
		String lecId = chatRoomVo.getLecId();
		Long userId = chatRoomVo.getUserId();
		String roomName = chatRoomVo.getRoomName();
		
		// 채팅방 생성
		ChatRoomVo chatRoomVo1 = chatService.insertRoom(lecId, userId, roomName);
		log.info("채팅방 생성 결과 -> chatRoomVo1 : " + chatRoomVo1);
		
		return ResponseEntity.ok(chatRoomVo1);
	}
	
	// 채팅방 입장
	@GetMapping("/chat/room/{roomId}")
	public String enterRoom(@PathVariable Long roomId, Model model, Principal principal) {
		
		// 1. 방 정보 조회
		ChatRoomVo room = chatService.findRoomById(roomId);
		
		if(room == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "채팅방이 존재하지 않습니다.");
		}
		
		Long userId = Long.parseLong(principal.getName());
		
		String userName = usersService.getUserName(userId);
		
		model.addAttribute("roomId", room.getRoomId());
		model.addAttribute("roomName", room.getRoomName());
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
		
		// 내가 참여한 채팅방 조회(교수용)
		List<ChatRoomVo> roomList = chatService.findRoomListProfessor(userId);
		
		// 각 채팅방에 마지막 메시지(미리보기 용) 넣기
		for(ChatRoomVo room : roomList) {
			ChatMessageVo lastMsg = chatService.findLastMessage(room.getRoomId());
			if(lastMsg != null) {
				room.setLastMessage(lastMsg.getMessage());
				room.setLastSentAt(lastMsg.getCreatedAt());
				
			}
		}
		
		model.addAttribute("roomList", roomList);
		
		return "chat/chatRoomList";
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
