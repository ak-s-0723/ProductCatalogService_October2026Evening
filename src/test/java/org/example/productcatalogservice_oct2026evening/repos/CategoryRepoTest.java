package org.example.productcatalogservice_oct2026evening.repos;

import org.example.productcatalogservice_oct2026evening.models.Category;
import org.example.productcatalogservice_oct2026evening.models.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CategoryRepoTest {

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ProductRepo productRepo;

    //@Test
    public void addProductsToRDS() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Iphone 15");
        product.setDescription("latest Iphone");
        Category category = new Category();
        category.setId(1L);
        category.setName("Phones");
        product.setCategory(category);
        categoryRepo.save(category);

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Samsung fold");
        product2.setDescription("latest samsung phone");
        product2.setCategory(category);
        productRepo.save(product2);
        productRepo.save(product);
    }

    //@Test
    //@Transactional
    public void testFetchTypes() {
        Optional<Category> categoryOptional = categoryRepo.findById(15L);
        Category category = categoryOptional.get();
        System.out.println(category.getName());
        for(Product product : category.getProducts()) {
            System.out.println(product.getName());
        }
    }

    //@Test
    //@Transactional
    public void testSomething() {
        for(Category category : categoryRepo.findAll()) {
            System.out.println(category.getName());
            for(Product product : category.getProducts()) {
                System.out.println(product.getName());
            }
        }
    }


    //@Test
    //@Transactional
    public void testQuery() {
        System.out.println(categoryRepo.getCategoryNameById(15L));
    }

}