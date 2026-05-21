package pAnwendung;

import pAnwendung.Controller.Controller_Product;
import pAnwendung.Entitäten.Product;
import pAnwendung.Repositorys.Product_Repository;

import java.util.List;
import java.util.Optional;
import static org.hamcrest.Matchers.hasSize;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Product_Test {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Product_Repository repo;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void test_Get_By_Id() throws Exception {

        Product product = new Product(10.0, "Käse");
        product.setProduct_number(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(product));

        when(repo.findById(0L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/products/0"))
                .andExpect(status().isNotFound());
    }

    @Test
    void test_Get_All() throws Exception {

        Product p1 = new Product(10.0, "Käse");
        p1.setProduct_number(1L);

        Product p2 = new Product(8.0, "Apfel");
        p2.setProduct_number(2L);

        when(repo.findAll()).thenReturn(List.of(p1, p2));

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                // Erstes Produkt (Index 0)
                .andExpect(jsonPath("$[0].product_number").value(1))
                .andExpect(jsonPath("$[0].product_name").value("Käse"))
                .andExpect(jsonPath("$[0].price").value(10.0))
                // Zweites Produkt (Index 1)
                .andExpect(jsonPath("$[1].product_number").value(2))
                .andExpect(jsonPath("$[1].product_name").value("Apfel"))
                .andExpect(jsonPath("$[1].price").value(8.0));
    }

    @Test
    void test_Create_Product() throws Exception {

        Product product = new Product(8.0, "Apfel");
        product.setProduct_number(1L);

        when(repo.save(any(Product.class))).thenReturn(product);

        mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/products/1"));
    }

    @Test
    void test_Delete_Product() throws Exception {

        when(repo.existsById(1L)).thenReturn(true);

        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNoContent());

        verify(repo, times(1)).deleteById(1L);
    }

    @Test
    void test_Delete_Product_Not_Found() throws Exception {

        when(repo.existsById(1L)).thenReturn(false);

        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNotFound());
    }
}
