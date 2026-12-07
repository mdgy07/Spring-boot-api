package sn.unchk.cours.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record OrderRequestDTO(
        @NotNull(message = "identifiant du client est obligatoire")
        Long clientId,

        @NotEmpty(message = "La commande doit contenir au moins un produit")
        @Valid
        List<OrderItemDTO> items
) {}