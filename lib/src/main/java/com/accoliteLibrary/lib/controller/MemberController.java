package com.accoliteLibrary.lib.controller;

import java.util.*;
import com.accoliteLibrary.lib.dto.MemberDTO;
import com.accoliteLibrary.lib.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/library/member")
public class MemberController {
    @Autowired
    MemberService memberService;
    @GetMapping("/all")
    public List<MemberDTO> getAllmembers()
    {
        return memberService.getAllmembers();
    }

    @PostMapping("/create")
    public void addMember(@RequestBody MemberDTO member)
    {
        memberService.addMember(member);
    }


    @GetMapping("/{id}")
    public MemberDTO getMemberById(@PathVariable Integer id)
    {
        return memberService.getMemberById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteMemberById(@PathVariable Integer id)
    {
        memberService.deleteMemberById(id);
    }
}
