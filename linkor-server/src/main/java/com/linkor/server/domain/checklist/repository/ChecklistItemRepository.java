package com.linkor.server.domain.checklist.repository;

import com.linkor.server.domain.checklist.entity.ChecklistItem;
import com.linkor.server.domain.user.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChecklistItemRepository extends JpaRepository<ChecklistItem, Long> {

    List<ChecklistItem> findByUserOrderBySortOrderAsc(User user);

    Optional<ChecklistItem> findByIdAndUser(Long id, User user);
}
