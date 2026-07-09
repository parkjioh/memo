package com.backend.memo.service;

import com.backend.memo.dto.*;
import com.backend.memo.entity.Memo;
import com.backend.memo.repository.MemoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemoService {
    private final MemoRepository memoRepository;

    @Transactional
    public CreateMemoResponse save(CreateMemoRequest request) {
        Memo memo = new Memo(
                request.getTitle(),
                request.getContent()
        );
        Memo savedMemo = memoRepository.save(memo);
        return new CreateMemoResponse(
                savedMemo.getId(),
                savedMemo.getTitle(),
                savedMemo.getContent()
        );
    }

    @Transactional(readOnly = true)
    public List<GetMemoResponse> getAll() {
        List<Memo> memos = memoRepository.findAll();
        List<GetMemoResponse> dtos = new ArrayList<>();

        for (Memo memo : memos) {
            GetMemoResponse dto = new GetMemoResponse(
                    memo.getId(),
                    memo.getTitle(),
                    memo.getContent()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public GetMemoResponse getOne(Long memoId) {
        Memo memo = memoRepository.findById(memoId).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 메모입니다.")
        );
        return new GetMemoResponse(
                memo.getId(),
                memo.getTitle(),
                memo.getContent()
        );

    }

    @Transactional
    public void delete(Long memoId) {
        boolean existence = memoRepository.existsById(memoId);
        if (!existence) {
            throw new IllegalStateException("해당 메모 없음!");
        }
        memoRepository.deleteById(memoId);
    }

    @Transactional
    public UpdateMemoResponse update(Long memoId, UpdateMemoRequest request) {
        Memo memo = memoRepository.findById(memoId).orElseThrow(
                () -> new IllegalStateException("메모가 없습니다.")
        );
        memo.upate(
                memo.getTitle(),
                memo.getContent()
        );

        return new UpdateMemoResponse(
                memo.getId(),
                memo.getTitle(),
                memo.getContent()
        );
    }
}
