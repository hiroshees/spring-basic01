package com.example.spring_basic01.product;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.NoSuchElementException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

  @Mock
  ProductRepository repository; // 偽物

  @InjectMocks
  ProductService service; // 偽物を渡して作る

  @Test
  void IDで商品を取得できる() {
    Product product = new Product();
    product.setName("ノート");
    when(repository.findById(1L)).thenReturn(Optional.of(product));

    Product result = service.findById(1L);

    assertThat(result.getName()).isEqualTo("ノート");
  }

  @Test
  void 存在しないIDは例外になる() {
    when(repository.findById(999L)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> service.findById(999L)).isInstanceOf(NoSuchElementException.class);
  }

  @Test
  void 削除はRepositoryに依頼する() {
    service.delete(1L);

    verify(repository).deleteById(1L);
  }
}
