package com.lifebox;

import com.lifebox.entity.Category;
import com.lifebox.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LifeBoxApplication {

    public static void main(String[] args) {
        SpringApplication.run(LifeBoxApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(CategoryRepository categoryRepository) {
        return args -> {
            if (categoryRepository.count() == 0) {
                String[][] defaultCategories = {
                    {"餐饮", "true"}, {"交通", "true"}, {"购物", "true"},
                    {"娱乐", "true"}, {"住房", "true"}, {"医疗", "true"},
                    {"教育", "true"}, {"其他支出", "true"},
                    {"工资", "false"}, {"兼职", "false"}, {"其他收入", "false"}
                };
                for (String[] cat : defaultCategories) {
                    Category c = new Category();
                    c.setName(cat[0]);
                    c.setIsExpense(Boolean.valueOf(cat[1]));
                    categoryRepository.save(c);
                }
            }
        };
    }
}
