package com.lifebox.repository;

import com.lifebox.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByIsIdleTrue();

    @Query(value = "SELECT * FROM items i WHERE i.warranty_months IS NOT NULL AND i.purchase_date IS NOT NULL " +
           "AND i.purchase_date <= CURDATE() " +
           "AND DATE_ADD(i.purchase_date, INTERVAL i.warranty_months MONTH) BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 7 DAY)", nativeQuery = true)
    List<Item> findItemsWithWarrantyExpiringSoon();
}
