package com.backend.memo.controller;

import com.backend.memo.dto.GetMemoResponse;
import com.backend.memo.dto.UpdateMemoRequest;
import com.backend.memo.dto.UpdateMemoResponse;
import com.backend.memo.entity.Memo;
import com.backend.memo.service.MemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemoController {

    private final MemoService memoService;

    @GetMapping("/memos")
    public ResponseEntity<List<GetMemoResponse>> getAll() {
        List<GetMemoResponse> result = memoService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/memos/{memoId}")
    public ResponseEntity<GetMemoResponse> getOne(Long memoId){
        GetMemoResponse result = memoService.getOne(memoId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/memos/{memoId}")
    public ResponseEntity<UpdateMemoResponse> update(
            @PathVariable Long memoId,
            @RequestBody UpdateMemoRequest request
            ) {
        UpdateMemoResponse result = memoService.update(memoId, request);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/memos/{memoId}")
    public ResponseEntity<Void> delete(@PathVariable Long memoId) {
        memoService.delete(memoId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
