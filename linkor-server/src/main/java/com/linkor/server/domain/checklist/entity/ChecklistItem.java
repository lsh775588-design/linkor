package com.linkor.server.domain.checklist.entity;

import com.linkor.server.domain.user.entity.User;
import com.linkor.server.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "checklist_items")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChecklistItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String itemName;

    @Column(nullable = false)
    private boolean checked;

    @Column(nullable = false)
    private int sortOrder;

    public static ChecklistItem create(User user, String itemName, int sortOrder) {
        ChecklistItem item = new ChecklistItem();
        item.user = user;
        item.itemName = itemName;
        item.checked = false;
        item.sortOrder = sortOrder;
        return item;
    }

    public void toggleChecked() {
        this.checked = !this.checked;
    }
}
