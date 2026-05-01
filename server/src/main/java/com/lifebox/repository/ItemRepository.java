package com.lifebox.repository;

import com.lifebox.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByIsIdleTrue();

    @Query("SELECT i FROM Item i WHERE i.warrantyMonths IS NOT NULL AND i.purchaseDate IS NOT NULL " +
           "AND i.purchaseDate <= CURRENT_DATE " +
           "AND FUNCTION('DATE_ADD', i.purchaseDate, i.warrantyMonths) BETWEEN CURRENT_DATE AND FUNCTION('DATE_ADD', CURRENT_DATE, 7)")
    List<Item> findItemsWithWarrantyExpiringSoon();
}
