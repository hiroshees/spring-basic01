package com.example.spring_basic01.mybatis;

import com.example.spring_basic01.product.Product;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ProductMapper {

  @Select("""
      SELECT id, name, category, price FROM product
      WHERE name LIKE CONCAT('%', #{keyword}, '%')
      ORDER BY id
      """)
  List<Product> search(String keyword);

  @Select("SELECT id, name, category, price FROM product WHERE id = #{id}")
  Product findById(Long id);

  @Insert("INSERT INTO product (name, category, price) VALUES (#{name}, #{category}, #{price})")
  @Options(useGeneratedKeys = true, keyProperty = "id") // 採番されたidを受け取る
  void insert(Product product);

  @Update("UPDATE product SET name = #{name}, category = #{category}, price = #{price} WHERE id = #{id}")
  int update(Product product);

  @Delete("DELETE FROM product WHERE id = #{id}")
  int delete(Long id);
}
