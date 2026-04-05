package com.financebackend.financebackend.controller;

import com.financebackend.financebackend.dto.RecordRequestDTO;
import com.financebackend.financebackend.dto.RecordResponseDTO;
import com.financebackend.financebackend.entity.FinancialRecord;
import com.financebackend.financebackend.service.RecordService;
import com.financebackend.financebackend.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class RecordController {
    private final RecordService service;

    @PostMapping
    public RecordResponseDTO create(@RequestBody RecordRequestDTO dto) {
        FinancialRecord r = MapperUtil.toEntity(dto);
        return MapperUtil.toDTO(service.create(r));
    }

    @GetMapping
    public List<RecordResponseDTO> getAll() {
        return service.getAll()
                .stream().map(MapperUtil::toDTO).toList();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}