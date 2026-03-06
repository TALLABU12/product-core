package sn.isi.l3gl.core.product_core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.isi.l3gl.core.product_core.model.Product;

@Repository
public interface ProductRepository
        extends JpaRepository<Product, Long> {
    long countByQuantityLessThanEqual(int threshold);
}
