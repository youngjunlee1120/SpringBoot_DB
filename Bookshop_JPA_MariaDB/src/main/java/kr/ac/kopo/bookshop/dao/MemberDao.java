package kr.ac.kopo.bookshop.dao;

import java.util.List;

import org.springframework.data.repository.Repository;

import kr.ac.kopo.bookshop.entity.Member;

public interface MemberDao extends Repository<Member, String>{

	List<Member> findAll();

	void save(Member item);

	Member findById(String id);

	void deleteById(String id);
	
	

}
