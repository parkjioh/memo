package com.backend.member.service;

import com.backend.member.dto.*;
import com.backend.member.entity.Member;
import com.backend.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    @Transactional
    public CreateMemberResponse save (CreateMemberRequest request) {
        Member member = new Member(
                request.getName(),
                request.getEmail(),
                request.getAddress()
        );
        Member savedMember = memberRepository.save(member);
        return new CreateMemberResponse(
                savedMember.getId(),
                savedMember.getName(),
                savedMember.getEmail(),
                savedMember.getAddress()
        );
    }

    @Transactional(readOnly = true)
    public List<GetMemberResponse> getAll() {
        List<Member> members = memberRepository.findAll();
        List<GetMemberResponse> dtos = new ArrayList<>();

        for (Member member : members) {
            GetMemberResponse dto = new GetMemberResponse(
                    member.getId(),
                    member.getName(),
                    member.getEmail(),
                    member.getAddress()
            );
            dtos.add(dto);
        }

        return dtos;
    }

    @Transactional(readOnly = true)
    public GetMemberResponse getOne(Long Id) {
        Member member = memberRepository.findById(Id).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 유저입니다.")
        );

        return new GetMemberResponse(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getAddress()
        );
    }

    @Transactional
    public UpdateMemberResponse update(Long memberId, UpdateMemberRequest request) {
        Member member = memberRepository.findById(memberId).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 유저입니다.")
        );
        member.update(
                request.getName(),
                request.getEmail(),
                request.getAddress()
        );

        return new UpdateMemberResponse(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getAddress()
        );
    }

    @Transactional
    public void delete(Long memberId) {
        boolean existence = memberRepository.existsById(memberId);
        if (!existence) {
            throw  new IllegalStateException("존재하지 않는 유저입니다.");
        }

        memberRepository.deleteById(memberId);
    }
}
