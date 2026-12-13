package pl.wsb.foodloop.category.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.foodloop.category.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}