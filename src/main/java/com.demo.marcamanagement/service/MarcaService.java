package com.demo.marcamanagement.service;

import com.demo.marcamanagement.model.Marca;
import java.util.List;
import java.util.Optional;

public interface MarcaService {

    /**
     * Retrieves all products
     * @return List of all products
     */
    List<Marca> getAllMarcas();

    /**
     * Retrieves a product by its ID
     * @param id The product ID
     * @return Optional containing the product if found, empty otherwise
     */
    Optional<Marca> getMarcaById(Long id);

    /**
     * Saves a new product
     * @param marca The product to save
     * @return The saved product with generated ID
     */
    Marca saveMarca(Marca marca);

    /**
     * Updates an existing product
     * @param marca The product to update
     * @return true if updated successfully, false otherwise
     */
    boolean updateMarca(Marca marca);

    /**
     * Deletes a product by its ID
     * @param id The product ID to delete
     * @return true if deleted successfully, false otherwise
     */
    boolean deleteMarca(Long id);
}