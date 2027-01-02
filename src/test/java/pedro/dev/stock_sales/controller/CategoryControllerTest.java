package pedro.dev.stock_sales.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import pedro.dev.stock_sales.dto.CategoryRequestDTO;
import pedro.dev.stock_sales.dto.CategoryResponseDTO;
import pedro.dev.stock_sales.exception.DuplicateResourceException;
import pedro.dev.stock_sales.exception.ResourceNotFoundException;
import pedro.dev.stock_sales.service.CategoryService;
import pedro.dev.stock_sales.tests.Factory;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
public class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Long existingId;
    private Long nonExistingId;
    private CategoryRequestDTO request;
    private CategoryResponseDTO dto;

    @BeforeEach
    void setUp() {
        existingId = 1L;
        nonExistingId = 99L;
        request = Factory.createCategoryRequestDTO();
        dto = Factory.createCategoryResponseDTO();
    }

    @Test
    public void findAllShouldReturnIsOk() throws Exception {
        when(service.findAll()).thenReturn(List.of(dto));

        mockMvc.perform(get("/categories").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Bebidas"));
    }

    @Test
    public void findByIdShouldReturnIsOkWhenIdExist() throws Exception {
        when(service.findById(existingId)).thenReturn(dto);

        mockMvc.perform(get("/categories/{id}", existingId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Bebidas"));
    }

    @Test
    public void findByIdShouldReturnIsNotFoundWhenIdDoesNotExist() throws Exception {
        when(service.findById(nonExistingId)).thenThrow(ResourceNotFoundException.class);

        mockMvc.perform(get("/categories/{id}", nonExistingId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Resource not found"));
    }

    @Test
    public void insertShouldReturnIsCreatedWhenValidData() throws Exception {
        when(service.insert(any())).thenReturn(dto);

        String jsonBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(post("/categories").content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Bebidas"))
                .andExpect(header().string("Location", "http://localhost/categories/1"));
    }

    @Test
    public void insertShouldReturnIsConflictWhenDuplicateName() throws Exception {
        when(service.insert(any())).thenThrow(DuplicateResourceException.class);

        String jsonBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(post("/categories").content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Duplicate Resource"));
    }

    @Test
    public void insertShouldReturnIsBadRequestWhenNameIsEmpty() throws Exception {
        CategoryRequestDTO requestInvalid = new CategoryRequestDTO("");

        String jsonBody = objectMapper.writeValueAsString(requestInvalid);

        mockMvc.perform(post("/categories").content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation error"))
                .andExpect(jsonPath("$.errors[0].fieldName").value("name"));

        verify(service, never()).insert(any());
    }

    @Test
    public void insertShouldReturnIsBadRequestWhenNameIsBlank() throws Exception {
        CategoryRequestDTO requestInvalid = new CategoryRequestDTO("   ");

        String jsonBody = objectMapper.writeValueAsString(requestInvalid);

        mockMvc.perform(post("/categories").content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation error"))
                .andExpect(jsonPath("$.errors[0].fieldName").value("name"));

        verify(service, never()).insert(any());
    }

    @Test
    public void insertShouldReturnIsBadRequestWhenNameExceeds100Characters() throws Exception {
        CategoryRequestDTO requestInvalid = new CategoryRequestDTO("a".repeat(101));

        String jsonBody = objectMapper.writeValueAsString(requestInvalid);

        mockMvc.perform(post("/categories").content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation error"))
                .andExpect(jsonPath("$.errors[0].fieldName").value("name"));

        verify(service, never()).insert(any());
    }

    @Test
    public void updateShouldReturnIsOkWhenIdExistAndValidData() throws Exception {
        when(service.update(eq(existingId), any())).thenReturn(dto);

        String jsonBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(put("/categories/{id}", existingId).content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Bebidas"));
    }

    @Test
    public void updateShouldReturnIsNotFoundWhenIdDoesNotExist() throws Exception {
        when(service.update(eq(nonExistingId), any())).thenThrow(ResourceNotFoundException.class);

        String jsonBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(put("/categories/{id}", nonExistingId).content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Resource not found"));
    }

    @Test
    public void updateShouldReturnIsConflictWhenNameDuplicate() throws Exception {
        when(service.update(eq(existingId), any())).thenThrow(DuplicateResourceException.class);

        String jsonBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(put("/categories/{id}", existingId).content(jsonBody)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Duplicate Resource"));
    }

    @Test
    public void updateShouldReturnIsBadRequestWhenNameIsEmpty() throws Exception {
        CategoryRequestDTO requestInvalid = new CategoryRequestDTO("");

        String jsonBody = objectMapper.writeValueAsString(requestInvalid);

        mockMvc.perform(put("/categories/{id}", existingId).content(jsonBody)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation error"))
                .andExpect(jsonPath("$.errors[0].fieldName").value("name"));

        verify(service, never()).update(any(), any());
    }

    @Test
    public void deleteShouldReturnIsNoContentWhenIdExist() throws Exception {
        doNothing().when(service).delete(existingId);

        mockMvc.perform(delete("/categories/{id}", existingId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    public void deleteShouldReturnIsNotFoundWhenIdDoesNotExist() throws Exception {
        doThrow(ResourceNotFoundException.class).when(service).delete(nonExistingId);

        mockMvc.perform(delete("/categories/{id}", nonExistingId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Resource not found"));
    }
}
