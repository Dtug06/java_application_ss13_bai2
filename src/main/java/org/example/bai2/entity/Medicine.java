package org.example.bai2.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Phần 1 - Phân tích
// Hibernate bắt buộc phải có @Id vì mỗi entity phải có định danh duy nhất để ORM theo dõi vòng đời object (persist, merge, update, delete) và map 1-1 với một dòng dữ liệu.
// Không có @Id, Hibernate không biết bản ghi nào là duy nhất để cập nhật/xóa, nên sẽ dừng ngay lúc khởi tạo metadata với lỗi No identifier specified for entity.
// Để tên bảng trong DB khác tên class Java, dùng @Table(name = "...") trên class entity.
// Ví dụ class Medicine nhưng bảng là medicines:
// @Entity
// @Table(name = "medicines")

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "unit", nullable = false, length = 100)
    private String unit;

    public Medicine() {
    }

    public Medicine(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
