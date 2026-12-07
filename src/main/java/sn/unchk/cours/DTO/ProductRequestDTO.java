package sn.unchk.cours.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ProductRequestDTO(
 @NotBlank(message = "le nom du produit est obligatoire ")
  String name,
 @Positive(message = "le prix du produit doit etre strictement positive")
  Double price
        ) {}
