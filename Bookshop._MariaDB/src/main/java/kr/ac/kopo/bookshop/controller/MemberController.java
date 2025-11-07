package kr.ac.kopo.bookshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;import org.springframework.core.codec.ByteArrayDecoder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import kr.ac.kopo.bookshop.model.Member;
import kr.ac.kopo.bookshop.model.RestResult;
import kr.ac.kopo.bookshop.service.MemberService;

@RestController
public class MemberController {
	@Autowired
	MemberService service;
	
	@GetMapping
	List<Member> list() {
		return service.list();
	} 
	
	@PostMapping
	ResponseEntity<RestResult<Member>> add(@Valid @RequestBody Member item, BindingResult bindingResult) {
		RestResult<Member> result = new RestResult<>();
		
		if (bindingResult.hasErrors()) {
			for (ObjectError error : bindingResult.getAllErrors())
				System.out.println(error.getDefaultMessage());
			
			result.setResult(false);
			result.setErrors(bindingResult.getAllErrors());
			result.setBody(item);
			result.setMessage("확인 후에 다시 요청하여 주시기 바랍니다.");
			
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
		}
		service.add(item);
		
		result.setResult(true);
		result.setBody(item);
		result.setMessage("등록되었습니다.");
		
		return ResponseEntity.status(HttpStatus.CREATED).body(result);
	}
	
	@PutMapping
	Member update(@RequestBody Member item) {
		service.update(item);
		
		return item;
	}
	
	@DeleteMapping("/{id}")
	void delete(@PathVariable String id) {
		service.delete(id);
	}

}
