package com.bt03.repository;

import com.bt03.model.entity.AppUser;
import com.bt03.model.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findByUser(AppUser user);
}