package pl.wsb.kregielnia.products.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kregielnia.products.entity.Products;

public interface ProductsRepository extends JpaRepository<Products, Long> {
}