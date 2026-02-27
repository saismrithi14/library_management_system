package com.accoliteLibrary.lib.service;

import com.accoliteLibrary.lib.dto.MemberDTO;
import com.accoliteLibrary.lib.model.Member;
import com.accoliteLibrary.lib.repo.MemberRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@Service
public class MemberService {
    @Autowired
    MemberRepo memberRepo;

    public List<MemberDTO> getAllmembers()
    {
        List<Member> member_objects = memberRepo.findAll();
        List<MemberDTO> final_members = member_objects.stream().map(MemberService::mapToMemberEntity).toList();
        return final_members;
    }

    private static MemberDTO mapToMemberEntity(Member mem)
    {
        MemberDTO member = new MemberDTO();
        member.setName(mem.getName());
        return member;
    }

    public void addMember(MemberDTO dto)
    {
        Member member = new Member();
        member.setName(dto.getName());
        memberRepo.save(member);
    }

    public void deleteMemberById(Integer id)
    {
        try
        {
            memberRepo.deleteById(id);
        }
        catch(EmptyResultDataAccessException e)
        {
            System.out.println(id + " doesn't exist");
        }
    }

    public MemberDTO getMemberById(Integer id)
    {
        Member member = memberRepo.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
        MemberDTO memberDTO = new MemberDTO();
        memberDTO.setName(member.getName());
        return memberDTO;
    }
}
