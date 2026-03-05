package com.ecommerce.product.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ecommerce.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	Page<Product> findByCategoryId(Long category,Pageable pageable);
	
	Page<Product> finByPriceBetween(Double min,Double max, Pageable pageable);
	
	Page<Product> findByNameContainingIgnoreCase(String keyword,Pageable pageable);
	
	@Query(" SEELCT p from Product p "+
	"where LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%')) "+
	"OR LOWER(p.description) LIKE LOWER(CONCAT('%',:keyword,'%')"	)
	Page<Product> searchProducts(@Param("keyword") String keyword,Pageable pageable);
	
	@Query("select p from Product p "+
	"where (:keyword is NULL or LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%'))) "+
			"AND (:keyword IS NULL OR p.category.id=:categoryId) "+
	"AND (p.price BETWEEN :minPrice AND :maxPrice)")
	
	Page<Product> advanceFilter(
			@Param("keyword") String keyword, 
			@Param("categoryId") Long categoryId,
			@Param("minPrice") double minPrice,
			@Param("maxPrice") double maxPrice,
			Pageable pageable);
	
	
}
