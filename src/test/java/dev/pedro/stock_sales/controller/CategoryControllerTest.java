package dev.pedro.stock_sales.controller;

import dev.pedro.stock_sales.dto.CategoryRequest;
import dev.pedro.stock_sales.dto.CategoryResponse;
import dev.pedro.stock_sales.exception.DuplicateNameException;
import dev.pedro.stock_sales.exception.NotAllowedException;
import dev.pedro.stock_sales.exception.ResourceNotFoundException;
import dev.pedro.stock_sales.service.CategoryService;
import dev.pedro.stock_sales.tests.Factory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.endsWith;

@WebMvcTest(CategoryController.class)
public class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryService service;

    @Autowired
    private ObjectMapper objectMapper;

    private CategoryRequest catRequest;
    private CategoryResponse catResponse;
    private Long existingId;
    private Long dependentId;
    private Long nonExistingId;
    private List<CategoryResponse> catsResponse;

    @BeforeEach
    public void setUp() {
        catRequest = Factory.createCategoryRequest();
        catResponse = Factory.createCategoryResponse();
        existingId = 1L;
        dependentId = 2L;
        nonExistingId = 99L;
        catsResponse = List.of(catResponse);
    }

    @Test
    public void findAllShouldReturnCategoryResponseList() throws Exception {
        when(service.findAll()).thenReturn(catsResponse);

        mockMvc.perform(get("/categories")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Fruits"));
    }

    @Test
    public void findByIdShouldReturnCategoryResponseWhenIdExists() throws Exception {
        when(service.findById(existingId)).thenReturn(catResponse);

        mockMvc.perform(get("/categories/{id}", existingId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(existingId))
                .andExpect(jsonPath("$.name").value("Fruits"));
    }

    @Test
    public void findByIdShouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        when(service.findById(nonExistingId)).thenThrow(ResourceNotFoundException.class);

        mockMvc.perform(get("/categories/{id}", nonExistingId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    public void insertShouldReturnCategoryResponseWhenValidData() throws Exception {
        when(service.insert(any())).thenReturn(catResponse);

        String jsonBody = objectMapper.writeValueAsString(catRequest);

        mockMvc.perform(post("/categories").content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(existingId))
                .andExpect(jsonPath("$.name").value("Fruits"))
                .andExpect(header().string("Location", endsWith("/categories/1")));
    }

    @Test
    public void insertShouldReturnBadRequestWhenNameIsEmpty() throws Exception {
        CategoryRequest invalidReq = new CategoryRequest(" ");

        String jsonBody = objectMapper.writeValueAsString(invalidReq);

        mockMvc.perform(post("/categories")
                .content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Validation error"))
                .andExpect(jsonPath("$.errors[0].field").value("name"));
    }

    @Test
    public void insertShouldReturnConflictWhenNameAlreadyExists() throws Exception {
        when(service.insert(any())).thenThrow(DuplicateNameException.class);

        String jsonBody = objectMapper.writeValueAsString(catRequest);

        mockMvc.perform(post("/categories")
                .content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict());
    }

    @Test
    public void updateShouldReturnCategoryResponseWhenIdExistsAndValidData() throws Exception {
        when(service.update(eq(existingId), any())).thenReturn(catResponse);

        String jsonBody = objectMapper.writeValueAsString(catRequest);

        mockMvc.perform(put("/categories/{id}", existingId)
                .content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(existingId))
                .andExpect(jsonPath("$.name").value("Fruits"));
    }

    @Test
    public void updateShouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        when(service.update(eq(nonExistingId), any())).thenThrow(ResourceNotFoundException.class);

        String jsonBody = objectMapper.writeValueAsString(catRequest);

        mockMvc.perform(put("/categories/{id}", nonExistingId)
                .content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    public void updateShouldReturnBadRequestWhenNameIsEmpty() throws Exception {
        CategoryRequest invalidReq = new CategoryRequest(" ");

        String jsonBody = objectMapper.writeValueAsString(invalidReq);

        mockMvc.perform(put("/categories/{id}", existingId)
                .content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Validation error"))
                .andExpect(jsonPath("$.errors[0].field").value("name"));
    }

    @Test
    public void updateShouldReturnConflictWhenNameBelongsToAnotherCategory() throws Exception {
        when(service.update(eq(existingId), any())).thenThrow(DuplicateNameException.class);

        String jsonBody = objectMapper.writeValueAsString(catRequest);

        mockMvc.perform(put("/categories/{id}", existingId)
                .content(jsonBody)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict());
    }

    @Test
    public void deleteShouldReturnNoContentWhenIdExistsAndHasNotProducts() throws Exception {
        mockMvc.perform(delete("/categories/{id}", existingId))
                .andExpect(status().isNoContent());
    }

    @Test
    public void deleteShouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        doThrow(ResourceNotFoundException.class).when(service).delete(nonExistingId);

        mockMvc.perform(delete("/categories/{id}", nonExistingId))
                .andExpect(status().isNotFound());
    }

    @Test
    public void deleteShouldReturnConflictWhenCategoryHasProducts() throws Exception {
        doThrow(NotAllowedException.class).when(service).delete(dependentId);

        mockMvc.perform(delete("/categories/{id}", dependentId))
                .andExpect(status().isConflict());
    }
}
