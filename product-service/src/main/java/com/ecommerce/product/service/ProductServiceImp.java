package com.ecommerce.product.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.product.dto.ProductDto;
import com.ecommerce.product.entity.Category;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.mapper.ProductMapper;
import com.ecommerce.product.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

	private final ProductRepository productRepo;
	private final ProductMapper productMapper;
	
	private final String uploadDir=System.getProperty("user.dir")+"/uploads/products";

	@Override
	public ProductDto createProduct(ProductDto dto) {
		Category category = null;
		if (dto.getCategoryId() != null) {
			category = new Category();
			category.setId(dto.getCategoryId());
		}
		Product product = productMapper.toEntity(dto, category);

		Product saved = productRepo.save(product);
		return productMapper.toDto(saved);
	}

	@Override
	public ProductDto updateProduct(Long id, ProductDto dto) {
		Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product is not Found"));

		product.setName(dto.getName());
		product.setDescription(dto.getDescription());
		product.setPrice(dto.getPrice());
		product.setDiscount(dto.getDiscount());
		if (dto.getCategoryId() != null) {
			Category category = new Category();
			category.setId(dto.getCategoryId());
			product.setCategory(category);
		}

		return productMapper.toDto(productRepo.save(product));
	}

	@Override
	public void deleteProduct(Long id) {

		productRepo.deleteById(id);
	}

	@Override
	public ProductDto getProductById(Long id) {
		Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product is not Found"));

		return productMapper.toDto(product);
	}

	@Override
	public Page<ProductDto> getAllProduct(int page, int size, String sortBy, String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<Product> productPage = productRepo.findAll(pageable);

		return productPage.map(productMapper::toDto);
	}

	@Override
	public Page<ProductDto> searchProduct(String keyword, int page, int size) {
		Pageable pageable = PageRequest.of(page, size);

		Page<Product> searchProducts = productRepo.searchProducts(keyword, pageable);
		return searchProducts.map(productMapper::toDto);
	}

	@Override
	public Page<ProductDto> filterProducts(Long categoryId, Double minPrice, Double maxPrice, int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		Page<Product> advanceFilter = productRepo.advanceFilter(null, categoryId, minPrice, maxPrice, pageable);

		return advanceFilter.map(productMapper::toDto);
	}

	@Override
	public Page<ProductDto> advanceFilter(String keyword, Long categoryId, Double minPrice, Double maxPrice, int page,
			int size, String sortBy, String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<Product> advanceFilter = productRepo.advanceFilter(keyword, categoryId, minPrice, maxPrice, pageable);
		return advanceFilter.map(productMapper::toDto);
	}

	@Override
	public ProductDto uploadImage(Long productId, MultipartFile file) throws IOException {
		Product product = productRepo.findById(productId)
				.orElseThrow(() -> new RuntimeException("Product Not Found Exception"));
		if (file.isEmpty()) {
			throw new RuntimeException("Image File is Empty");
		}
		long maxSize = 2 * 1024 * 1024;// 2MB

		if (file.getSize() > maxSize) {
			throw new RuntimeException("File Size Must be 2MB");
		}
//Mime type basically content Checking
		List<String> allowedType = List.of("image/jpeg", "image/png", "image/jpg");
		if (!allowedType.contains(file.getContentType())) {
			throw new RuntimeException("Only Jpeg, Png and Jpg are allowed");
		}

		String originalFilename = file.getOriginalFilename();

		if (originalFilename == null || !originalFilename.contains(".")) {

			throw new RuntimeException("Invalid Extension");
		}
		String ext = originalFilename.substring(originalFilename.lastIndexOf(".")+1).toLowerCase();
		List<String> AllowedExt=List.of("jpg","jpeg","png");
		if(!AllowedExt.contains(ext)) {
			throw new RuntimeException("Invalid File Extension");
		}
		
		File folder=new File(uploadDir);
		if(!folder.exists()) {
			folder.mkdir();
		}
		String fileName=UUID.randomUUID().toString()+"."+ext;
		
		Path filePath = Paths.get(uploadDir+fileName);
		
		Files.write(filePath, file.getBytes());
		
		String imageUrl="/products/images/"+fileName;
		product.setImageUrl(imageUrl);
		
		Product saved = productRepo.save(product);
		
		return productMapper.toDto(saved);
	}

}
