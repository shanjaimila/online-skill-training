

package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@Service
public class MemberServiceImpl implements MemberService {

  @Autowired
  private MemberRepository repository;

  @Override
  public Member addMember(Member member) {
    return repository.save(member);
  }

  @Override
  public Member getMemberById(Long id) {
    return repository.findById(id).orElse(null);
  }
  @Override
  public List<Member> findAll() {
    return repository.findAll();
  }

  @Override
  public Member updateMember(Long id, Member member) {
    Member existing = repository.findById(id).orElse(null);
    if (existing != null) {
      existing.setName(member.getName());
      existing.setEmail(member.getEmail());
      return repository.save(existing);
    }
    return null;
  }

  @Override
  public List<Member> getMembers(int page, int size) {
    return repository.findAll(PageRequest.of(page, size)).getContent();
  }
}

