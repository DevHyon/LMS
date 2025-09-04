package kr.or.ddit.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.UsersMapper;
import kr.or.ddit.service.UsersService;
import kr.or.ddit.util.UploadController;
import kr.or.ddit.vo.UsersVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class UsersServiceImpl implements UsersService {
	
	private final UploadController uploadController;
	
	private final UsersMapper usersMapper;
	

	@Override
	public UsersVo findByUserId(Long userId) {
		return usersMapper.findByUsername(userId);
	}

	@Override
	public boolean isAdmin(Long userId) {
		boolean isAdmin = false;
		
		int result = usersMapper.isAdmin(userId);
		if(result == 1) isAdmin = true;
		
		return isAdmin;
		
	}

	@Override
	public String getUserName(Long userId) {
		return this.usersMapper.getUserName(userId);
	}

	@Override
	public boolean roleProfessor(Long userId) {
		String userRole = this.usersMapper.roleProfessor(userId);
		if(userRole != null) return true;
		
		return false;
	}

	@Override
	public int mypageFile(UsersVo usersVo) {
		MultipartFile[] multipartFiles = usersVo.getUploadFiles();
		log.info("mypageFile -> multipartFiles : " + multipartFiles);
		
		// 첨부파일 없을때는 fileGroupNo 생성안하게 처리
		if(multipartFiles != null && multipartFiles.length > 0) {
			boolean hasRealFile = false;
			
			for(MultipartFile mf : multipartFiles) {
				if(mf != null && !mf.isEmpty()) {
					hasRealFile = true;
					break;
				}
			}
			
			if(hasRealFile) {
				// fileGroupNo insert 및 파일상세테이블에 파일 insert
				long fileGroupNo = this.uploadController.multiImageUpload(multipartFiles);
				log.info("volFile -> fileGroupNo : " + fileGroupNo);
				
				// fileGroupNo 세팅
				usersVo.setFileGroupNo(fileGroupNo);
				log.info("mypageFile -> usersVo(fileGroupNo 세팅 후) : " + usersVo);
				
			}
		}
		
		int result = this.usersMapper.mypageImgUpload(usersVo);
		log.info("mypageFile -> mypageImgUpload -> result : " + result);
		
		return result;
	}

	@Override
	public boolean roleSchool(Long userId) {
		String userRole = this.usersMapper.roleSchool(userId);
		if(userRole != null) return true;
		
		return false;
	}

	@Override
	public String role(Long userId) {
		return this.usersMapper.role(userId);
	}

}
