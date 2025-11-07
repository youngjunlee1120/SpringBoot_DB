package kr.ac.kopo.bookshop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.ac.kopo.bookshop.dao.MemberDao;
import kr.ac.kopo.bookshop.entity.Member;

@Service
public class MemberServiceImpl implements MemberService {
	@Autowired
	MemberDao dao;
	
	@Override
	public List<Member> list() {
		return dao.findAll();
	}

	@Override
	public void add(Member item) {
		dao.save(item);
		
	}

	@Override
	public Member item(String id) {	
		return dao.findById(id);
	}

	@Override
	public void update(Member item) {	
		dao.save(item);
	}

	@Override
	public void delete(String id) {
		dao.deleteById(id);
	}

}
