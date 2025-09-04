package kr.or.ddit.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.FileMapper;
import kr.or.ddit.mapper.VolMapper;
import kr.or.ddit.service.VolService;
import kr.or.ddit.util.UploadController;
import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.VolApplyVo;
import kr.or.ddit.vo.VolVo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class VolServiceImpl implements VolService {
	
	private final UploadController uploadController;
	
	@Autowired
	VolMapper volMapper;
	
	@Autowired
	FileMapper fileMapper;
	
	VolServiceImpl(UploadController uploadController) {
        this.uploadController = uploadController;
    }

	@Override
	public List<VolVo> volList(Map<String, Object> param) {
		return volMapper.volList(param);
	}
	
	@Override
	public int volFile(VolVo volVo) {
		
		MultipartFile[] multipartFiles = volVo.getUploadFiles();
		log.info("volFile -> multipartFiles : " + multipartFiles);
		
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
				volVo.setVolFileGroupNo(fileGroupNo);
				log.info("volFile -> VolVo(fileGroupNo 세팅 후) : " + volVo);
			}
		}
		
		int result = this.volMapper.volInsertForm(volVo);
		log.info("volFile -> result : " + result);
		
		
		
		return result;
	}

	@Override
	public VolVo volDetail(Long volId) {
		return volMapper.volDetail(volId);
	}

	@Override
	public List<FileDetailVo> fileList(long volFileGroupNo) {
		return volMapper.fileList(volFileGroupNo);
	}

	@Override
	public boolean deleteFileById(FileDetailVo vo) {
		boolean result = false;
		int result1 = volMapper.deleteFileById(vo);
		if(result1 == 1) result = true; 
		
		return result;
	}

	@Override
	public int volFileUpdate(VolVo volVo) {
		MultipartFile[] multipartFiles = volVo.getUploadFiles();
		log.info("volFile -> multipartFiles : " + multipartFiles);
		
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
				log.info("hasRealFile!!!!!!!!!!!!!!!!!!!!!!!!");
				
				// 기존에 첨부파일이 DB에 있는지 확인
				Long OrgFileGroupNo = volVo.getVolFileGroupNo();
				log.info("volFileUpdate -> OrgFileGroupNo : " + OrgFileGroupNo);
				
				Long checkFileGroupNo = fileMapper.checkFileGroupNo(OrgFileGroupNo);
				// 기존 첨부파일이 없다면 새로운 FILE_GROUP_NO를 추가하여 첨부파일 업데이트
				if(checkFileGroupNo == null) {
					log.info("checkFileGroupNo가 NULLOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
					
					long fileGroupNo = this.uploadController.multiImageUploadUpdate1(multipartFiles);
					log.info("volFile -> fileGroupNo : " + fileGroupNo);
					
					// fileGroupNo 세팅
					volVo.setVolFileGroupNo(fileGroupNo);
					log.info("volFile -> VolVo(fileGroupNo 세팅 후) : " + volVo);
					
				}
				else {
					log.info("checkFileGroupNo가 NULLXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
					// 기존 첨부파일이 있다면 기존의 FILE_GROUP_NO에 FILE_ID를 이어서 추가하여 수정
					long fileGroupNo = this.uploadController.multiImageUploadUpdate2(multipartFiles, checkFileGroupNo);
					log.info("volFile -> fileGroupNo : " + fileGroupNo);
					
					// fileGroupNo 세팅
					volVo.setVolFileGroupNo(fileGroupNo);
					log.info("volFile -> VolVo(fileGroupNo 세팅 후) : " + volVo);
				}
				
				
			}
		}
		
		int result = this.volMapper.volUpdateForm(volVo);
		log.info("volFile -> result : " + result);
		
		
		
		return result;
	}

	@Override
	public int fileGroupNoCount(long fileGroupNo) {
		return volMapper.fileGroupNoCount(fileGroupNo);
	}

	@Override
	public boolean deleteFileGroupNo(long fileGroupNo) {
		boolean result = false;
		int result1 = volMapper.deleteFileGroupNo(fileGroupNo);
		if(result1 == 1) result = true; 
		
		return result;
	}

	@Override
	public int boardCount() {
		return volMapper.boardCount();
	}

	@Override
	public int volApply(VolApplyVo volApplyVo) {
		return this.volMapper.volApply(volApplyVo);
	}

	@Override
	public List<VolApplyVo> volApplyList(Map<String, Object> param) {
		return this.volMapper.volApplyList(param);
	}

	@Override
	public void cancelApply(Long userId, Long volId) {
		this.volMapper.cancelApply(userId, volId);
	}

	@Override
	public int volDelete(long volId) {
		return this.volMapper.volDelete(volId);
	}


}
