package org.example.bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductService.ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private ProductService.Product product;

    @BeforeEach
    void setUp() {
        product = new ProductService.Product("P01", 100);
    }

    @Test
    @DisplayName("Thêm hàng hợp lệ")
    void themHangHopLe() {
        when(productRepository.findById("P01")).thenReturn(Optional.of(product));

        int result = productService.updateStock("P01", 50);

        assertThat(result).isEqualTo(150);
        verify(productRepository).save(product);
    }

    @Test
    @DisplayName("Trừ hàng hợp lệ")
    void truHangHopLe() {
        when(productRepository.findById("P01")).thenReturn(Optional.of(product));

        int result = productService.updateStock("P01", -30);

        assertThat(result).isEqualTo(70);
        verify(productRepository).save(product);
    }

    @Test
    @DisplayName("Trừ nhiều hơn tồn kho")
    void truNhieuHonTonKho() {
        when(productRepository.findById("P01")).thenReturn(Optional.of(product));

        assertThatThrownBy(() -> productService.updateStock("P01", -200))
                .isInstanceOf(IllegalArgumentException.class);

        verify(productRepository, never()).save(any());
    }

    @Test
    @DisplayName("Sản phẩm không tồn tại")
    void sanPhamKhongTonTai() {
        when(productRepository.findById("P99")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.updateStock("P99", 10))
                .isInstanceOf(IllegalArgumentException.class);

        verify(productRepository, never()).save(any());
    }

    @Test
    @DisplayName("Kiểm tra save được gọi")
    void kiemTraSaveduocGoi() {
        when(productRepository.findById("P01")).thenReturn(Optional.of(product));

        productService.updateStock("P01", 10);

        verify(productRepository, times(1)).save(product);
    }
}
