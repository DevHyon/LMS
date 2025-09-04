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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletResponse;
import kr.or.ddit.mapper.FileMapper;
import kr.or.ddit.mapper.UsersMapper;
import kr.or.ddit.service.DeptService;
import kr.or.ddit.service.LecService;
import kr.or.ddit.service.SubService;
import kr.or.ddit.service.UsersService;
import kr.or.ddit.service.VolService;
import kr.or.ddit.vo.DeptVo;
import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.LecVo;
import kr.or.ddit.vo.PagingVo;
import kr.or.ddit.vo.ScheduleVo;
import kr.or.ddit.vo.SubVo;
import kr.or.ddit.vo.UsersVo;
import kr.or.ddit.vo.VolVo;
import lombok.extern.slf4j.Slf4j;

@RequestMapping("/school")
@Slf4j
@Controller
public class SchoolController {
	
	@Autowired
	private DeptService deptService;
	
	@Autowired
	private SubService subService;
	
	@Autowired
	private VolService volService;
	
	@Autowired
	private FileMapper fileMapper;
	
	@Autowired
	private LecService lecService;
	
	@Autowired
	private UsersMapper usersMapper;
	
	@Autowired
	private UsersService usersService;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	// ProfessorController 안의 모든 요청에서 공통으로 사용되는거 적기 
	@ModelAttribute
	public void commonCode(Model model, Principal principal) {
		Long userId = Long.parseLong(principal.getName());
		
		// 권한(String)
		String role = usersService.role(userId);
		log.info("school -> commonCode -> role : " + role);
		
		// 파일그룹번호 가져오기
		Long fileGroupNo = usersMapper.getFileGroupNoById(userId);
		
		// fileGroupNo로 파일 상세 정보 가져오기
		FileDetailVo profileFile = fileMapper.getFileDetailByNo(fileGroupNo);
		
		
		model.addAttribute("role", role);
		model.addAttribute("userId", userId);
		model.addAttribute("profileFile", profileFile);
	}
	
	@GetMapping("/main")
	public String main(Authentication authentication, Principal principal) {
		
		if(authentication == null) return "redirect:/login";
		
		String userId = authentication.getName();
		log.info("loginPost -> userId : " + userId);
		
		String userId2 = principal.getName();
		log.info("loginPost -> userId2 : " + userId2);
		
		System.out.println("principal type: " + authentication.getPrincipal().getClass());
		
		return "main/mainSchool";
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
		
		return "redirect:/school/mypage";
		
	}
	
	// 프로필 이미지 출력
	@GetMapping("/profileImage")
	@ResponseBody
	public ResponseEntity<Resource> showProfileImage(@RequestParam("fileGroupNo") long fileGroupNo) throws IOException {
	    FileDetailVo file = fileMapper.getFileDetailByNo(fileGroupNo); // fileId로 단건 조회
	    log.info("showProfileImage->fileGroupNo : " + fileGroupNo);
	    
	    // 물리 경로
	    File imgFile = new File("C:/upload" + file.getFileSaveLocation());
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
            return "redirect:/school/mypage"; // 에러 메시지 전달해서 모달 다시 열어도 됨
        }
		
		// 새 비밀번호 확인
        if (!newPw.equals(confirmPw)) {
        	redirectAttributes.addFlashAttribute("msg", "새 비밀번호가 일치하지 않습니다.");
            return "redirect:/school/mypage";
        }
		
        // 비번 업데이트
        String encPw = passwordEncoder.encode(newPw);
        Map<String, Object> param = new HashMap<>();
        param.put("userId", userId);
        param.put("userPassword", encPw);
        
        int result = usersMapper.updatePassword(param);
        log.info("비번 업데이트 결과 -> result : " + result);
		
        redirectAttributes.addFlashAttribute("msg", "비밀번호가 성공적으로 변경되었습니다.");
		
		return "redirect:/school/mypage";
		
	}
	
	// 학과 목록화면
	@GetMapping("deptList.do")
	public String deptList(@RequestParam(required = false) String deptName,
						@RequestParam(value="page", required=false, defaultValue="1") int page,
						@RequestParam Map<String, Object> param, Model model) {
		
		// 1. 전체 데이터 수 조회
		int totalCnt = deptService.boardCount();
		
		// 2. PagingVo 공용 사용
		PagingVo paging = new PagingVo(page, totalCnt);
		
		// 3. 검색/파라미터와 startRow/endRow 추가
		param.put("startRow", paging.getStartRow());
		param.put("endRow", paging.getEndRow());
		
		
		// 학과 전체 리스트
		List<DeptVo> deptList = deptService.deptList(param);
		
		model.addAttribute("deptList", deptList);
		model.addAttribute("paging", paging);
		model.addAttribute("param", param);
		return "dept/deptList";
	}
	
	// 학과 등록 화면
	@GetMapping("/deptInsert.do")
	public String deptInsert() {
		
		
		return "dept/deptInsert";
	}
	
	// 학과 등록 중복 검색
	@ResponseBody
	@PostMapping("/deptSearch.do")
	public String deptSearch(@RequestBody String deptCode) {
		log.info("deptSearch -> deptCode : " + deptCode);
		
		int result = deptService.deptSearch(deptCode);
		
		return result == 0 ? "success" : "fail";
	}
	
	// 학과 등록
	@PostMapping("/deptInsertForm.do")
	public String deptInsertForm(DeptVo deptVo) {
		log.info("deptInsertForm -> deptVo : " + deptVo);
		
		int result = deptService.deptInsertForm(deptVo);
		
		return "redirect:/school/deptList.do";
	}
	
	// 과목 목록
	@GetMapping("/subList.do")
	public String subList(@RequestParam(required = false) String deptCode, @RequestParam(required = false) String subType,
							@RequestParam(required = false) String subName, Model model) {
		
		// 검색 조건을 vo에 담아서 전달
		SubVo vo = new SubVo();
		vo.setDeptCode(deptCode);
		vo.setSubType(subType);
		vo.setSubName(subName);
		
		// 초기 전체 과목 리스트
		List<SubVo> subjectList = subService.list(vo);
		
		// 학과 전체 리스트
		List<DeptVo> deptList = deptService.getSubjectTypes();
		
		model.addAttribute("subjectList", subjectList);
		model.addAttribute("deptList", deptList);
		return "sub/subList";
	}
	
	// 과목 등록
	@GetMapping("/subInsert.do")
	public String subInsert(Authentication authentication, Principal principal, Model model) {
		
		// 학과 리스트 가져오기
		List<DeptVo> subjectTypeList = deptService.getSubjectTypes();
		log.info("subInsert -> subjectTypeList : " + subjectTypeList);
		
		// 등록자 ID 가져오기
		String userId = principal.getName();
		log.info("subInsert -> userId : " + userId);
		
		
		model.addAttribute("userId", userId);
		model.addAttribute("subjectTypeList", subjectTypeList);
		
		return "sub/subInsert";
	}
	
	// 과목 코드 검색
	@ResponseBody
	@PostMapping("/subCodeSearch.do")
	public String subCodeSearch(@RequestBody String subCode) {
		log.info("subCodeSearch -> subCode : " + subCode);
		
		int result = subService.subCodeSearch(subCode);
		log.info("subCodeSearch -> result : " + result);
		
		
		return result == 0 ? "success" : "fail";
	}
	
	// 과목 등록
	@PostMapping("/subInsertForm.do")
	public String subInsertForm(SubVo subVo) {
		
		log.info("subInsertForm -> subVo : " + subVo);
		
		int result = subService.subInsertForm(subVo);
		
		return "redirect:/school/subList.do";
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
	public String volDetail(@RequestParam("volId") Long volId, Model model) {
		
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
		model.addAttribute("vol", vol);
		
		return "vol/volDetail";
	}
	
	// 봉사활동 등록 화면
	@GetMapping("/volInsert.do")
	public String volInsert(Principal principal, Model model) {
		
		String userId = principal.getName();
		
		model.addAttribute("userId", userId);
		
		return "vol/volInsert";
	}
	
	// 봉사활동 등록
	@PostMapping("/volInsertForm.do")
	public String volInsertForm(@ModelAttribute VolVo volVo) {
		
		log.info("volInsertForm -> volVo : " + volVo);
		
		
		// 파일처리 및 봉사활동 등록 처리
		int result = volService.volFile(volVo);
		log.info("volInsertForm -> result : " + result);
		
		
		return "redirect:/school/volList.do";
	}
	
	// 봉사활동 수정화면
	@GetMapping("/volUpdate.do")
	public String volUpdate(@RequestParam("volId") long volId, Model model, Principal principal) {
		
		String userId = principal.getName();
		
		VolVo vol = volService.volDetail(volId);
		log.info("volDetail -> vol : " + vol);
		
		long volFileGroupNo = vol.getVolFileGroupNo();
		log.info("volDetail -> volFileGroupNo : " + volFileGroupNo);
		
		// 파일첨부 리스트 조회
		List<FileDetailVo> fileList = new ArrayList<>(); 
		fileList = volService.fileList(volFileGroupNo);
		log.info("volDetail -> fileList : " + fileList);
		
		model.addAttribute("userId", userId);
		model.addAttribute("fileGroupNo", volFileGroupNo);
		model.addAttribute("fileList", fileList);
		model.addAttribute("vol", vol);
		
		return "vol/volUpdate";
	}
	
	// 봉사활동 게시글 삭제
	@GetMapping("/volDelete.do")
	public String volDelete(@RequestParam("volId") long volId) {
		
		log.info("volDelete -> volId : " + volId);
		
		// 봉사활동 해당 게시글 삭제
		int result = volService.volDelete(volId);
		
		log.info("volDelete -> result : " + result);
		
		return "redirect:/school/volList.do";
	}
	

	@PostMapping("/deleteFile")
	@ResponseBody
	public Map<String, Object> deleteFile(@RequestParam int fileId, @RequestParam long fileGroupNo) {
	    Map<String, Object> result = new HashMap<>();
	    FileDetailVo vo = new FileDetailVo();
	    vo.setFileId(fileId);
	    vo.setFileGroupNo(fileGroupNo);
	    try {
	        // 파일 DB에서 삭제 + 실제 파일도 삭제
	        boolean deleted = volService.deleteFileById(vo);
	        result.put("success", deleted);
	    } catch(Exception e) {
	        result.put("success", false);
	        result.put("msg", "삭제 실패");
	    }
	    return result;
	}
	
	@PostMapping("/deleteFileGroupNo")
	@ResponseBody
	public Map<String, Object> deleteFileGroupNo(@RequestParam int fileId, @RequestParam long fileGroupNo) {
		Map<String, Object> result = new HashMap<>();
		try {
			int cnt = volService.fileGroupNoCount(fileGroupNo);
			log.info("deleteFileGroupNo -> cnt : " + cnt);
			
			// cnt가 0이면 fileGroupNo 삭제하기
			if(cnt == 0) {
				boolean deleted = volService.deleteFileGroupNo(fileGroupNo);
				result.put("success", deleted);
			}
			result.put("success", true);
		} catch(Exception e) {
			result.put("success", false);
			result.put("msg", "fileGroupNo 삭제 실패");
		}
		return result;
	}
	
	@PostMapping("/volUpdateForm.do")
	public String volUpdateForm(@ModelAttribute VolVo volVo) {
		
		log.info("volUPdateForm -> volVo : " + volVo);
		
		// 파일처리 및 봉사활동 등록 처리
		int result = volService.volFileUpdate(volVo);
		log.info("volInsertForm -> result : " + result);
		
		long volId = volVo.getVolId();
		
		return "redirect:/school/volDetail.do?volId=" + volId;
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




