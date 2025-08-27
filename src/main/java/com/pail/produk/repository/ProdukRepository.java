package com.pail.produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pail.produk.model.Produk;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {
    
}
