package sn.unchk.cours.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.unchk.cours.DTO.ProductRequestDTO;
import sn.unchk.cours.DTO.ProductResponseDTO;
import sn.unchk.cours.Entity.Product;
import sn.unchk.cours.Repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // CREATE
    public ProductResponseDTO saveProduct(ProductRequestDTO dto) {
        if (productRepository.existsByName(dto.name())) {
            throw new RuntimeException("Un produit avec ce nom existe déjà : " + dto.name());
        }

        Product product = new Product();
        product.setName(dto.name());
        product.setPrice(dto.price());

        Product saved = productRepository.save(product);
        return mapToResponseDTO(saved);
    }

    // READ (Tous)
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    // READ (Par ID)
    public ProductResponseDTO getProductById(Long id) {
        Product product = findEntityById(id);
        return mapToResponseDTO(product);
    }

    // UPDATE
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Product product = findEntityById(id);

        if (productRepository.existsByNameAndIdNot(dto.name(), id)) {
            throw new RuntimeException("Un autre produit utilise déjà ce nom : " + dto.name());
        }

        product.setName(dto.name());
        product.setPrice(dto.price());

        Product updated = productRepository.save(product);
        return mapToResponseDTO(updated);
    }

    // DELETE
    public void deleteProduct(Long id) {
        Product product = findEntityById(id);
        productRepository.delete(product);
    }

    // Méthodes utilitaires internes
    private Product findEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable avec l'id : " + id));
    }

    private ProductResponseDTO mapToResponseDTO(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}