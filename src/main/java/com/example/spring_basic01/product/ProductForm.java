package com.example.spring_basic01.product;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductForm {
  private Long id;

  @NotBlank(message = "商品名を入力してください")
  @Size(max = 50, message = "商品名は50文字以内です")
  private String name;

  @NotBlank(message = "分類を入力してください")
  @Size(max = 30, message = "分類は30文字以内です")
  private String category;

  @NotNull(message = "価格を入力してください")
  @Min(value = 0, message = "価格は0以上です")
  private Integer price; // 未入力をnullで受け取るためInteger

  public static ProductForm from(Product p) {
    ProductForm form = new ProductForm();
    form.id = p.getId();
    form.name = p.getName();
    form.category = p.getCategory();
    form.price = p.getPrice();
    return form;
  }

  public Product toProduct() {
    Product p = new Product();
    p.setId(id);
    p.setName(name);
    p.setCategory(category);
    p.setPrice(price);
    return p;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public Integer getPrice() {
    return price;
  }

  public void setPrice(Integer price) {
    this.price = price;
  }
}
