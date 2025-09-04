package kr.or.ddit.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.mapper.SubMapper;
import kr.or.ddit.service.SubService;
import kr.or.ddit.vo.SubVo;

@Service
public class SubServiceImpl implements SubService {
	
	@Autowired
	private SubMapper subMapper;

	@Override
	public int subCodeSearch(String subCode) {
		return subMapper.subCodeSearch(subCode);
	}

	@Override
	public int subInsertForm(SubVo subVo) {
		return subMapper.subInsertForm(subVo);
	}

	@Override
	public List<SubVo> list(SubVo vo) {
		return subMapper.list(vo);
	}

	@Override
	public String subName(String lecId) {
		return subMapper.subName(lecId);
	}

}
