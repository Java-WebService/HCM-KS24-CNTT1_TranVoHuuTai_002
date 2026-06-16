package com.example.hkt.service;

import com.example.hkt.model.dto.GamingGearDTO;
import com.example.hkt.model.dto.PatchGamingGearDTO;
import com.example.hkt.model.entity.GamingGear;
import com.example.hkt.repository.GamingGearRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GamingGearService {
    private final GamingGearRepository repo;

    public List<GamingGear> getAll() {
        return repo.findAll();
    }

    public GamingGear getById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("GamingGear not found with id: " + id));
    }

    // POST — tạo mới (không truyền id, DB tự generate)
    public GamingGear create(GamingGearDTO dto) {
        GamingGear gear = GamingGear.builder()
                .product_name(dto.getProduct_name())
                .serial_code(dto.getSerial_code())
                .price(dto.getPrice())
                .type(dto.getType())
                .isDeleted(dto.getIsDeleted() != null ? dto.getIsDeleted() : false)
                .build();
        return repo.save(gear);
    }

    // PUT — cập nhật toàn bộ (ghi đè tất cả các trường)
    public GamingGear update(Integer id, GamingGearDTO dto) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("GamingGear not found with id: " + id);
        }
        GamingGear gear = GamingGear.builder()
                .id(id)
                .product_name(dto.getProduct_name())
                .serial_code(dto.getSerial_code())
                .price(dto.getPrice())
                .type(dto.getType())
                .isDeleted(dto.getIsDeleted() != null ? dto.getIsDeleted() : false)
                .build();
        return repo.save(gear);
    }

    // PATCH — cập nhật một phần (chỉ ghi đè các trường được gửi lên)
    public GamingGear patch(Integer id, PatchGamingGearDTO dto) {
        GamingGear existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("GamingGear not found with id: " + id));

        if (dto.getProduct_name() != null) {
            existing.setProduct_name(dto.getProduct_name());
        }
        if (dto.getSerial_code() != null) {
            existing.setSerial_code(dto.getSerial_code());
        }
        if (dto.getPrice() != null) {
            existing.setPrice(dto.getPrice());
        }
        if (dto.getType() != null) {
            existing.setType(dto.getType());
        }
        if (dto.getIsDeleted() != null) {
            existing.setIsDeleted(dto.getIsDeleted());
        }

        return repo.save(existing);
    }

    public void delete(Integer id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("GamingGear not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
