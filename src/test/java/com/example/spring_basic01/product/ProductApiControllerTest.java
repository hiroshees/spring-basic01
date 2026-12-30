package com.example.spring_basic01.product;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.spring_basic01.security.SecurityConfig;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProductApiController.class)
@Import(SecurityConfig.class) // 自分のセキュリティ設定を使う
class ProductApiControllerTest {

  @Autowired
  MockMvc mvc;

  @MockitoBean
  ProductService service;

  @Test
  void 未ログインは401() throws Exception {
    mvc.perform(get("/api/products/1")).andExpect(status().isUnauthorized());
  }

  @Test
  @WithMockUser(roles = "USER")
  void 商品を取得できる() throws Exception {
    Product product = new Product();
    product.setId(1L);
    product.setName("ノート");
    product.setCategory("文具");
    product.setPrice(200);
    when(service.findById(1L)).thenReturn(product);

    mvc.perform(get("/api/products/1")).andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value("ノート"));
  }

  @Test
  @WithMockUser(roles = "USER")
  void 存在しないIDは404() throws Exception {
    when(service.findById(999L)).thenThrow(new NoSuchElementException());

    mvc.perform(get("/api/products/999")).andExpect(status().isNotFound());
  }

  @Test
  @WithMockUser(roles = "USER")
  void 一般ユーザーは登録できない() throws Exception {
    mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content("""
        {"name":"消しゴム","category":"文具","price":80}
        """)).andExpect(status().isForbidden());
  }

  @Test
  @WithMockUser(roles = "ADMIN")
  void 価格が負なら400() throws Exception {
    mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content("""
        {"name":"消しゴム","category":"文具","price":-1}
        """)).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.price").exists());
  }
}
