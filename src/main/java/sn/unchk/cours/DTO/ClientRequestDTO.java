package sn.unchk.cours.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClientRequestDTO(
        @NotBlank(message = "firstname est obligatoire")
        @Size(max = 150, message = "Le prénom ne doit pas dépasser 150 caractères")
        String firstname,

        @NotBlank(message = "lastname est obligatoire")
        String lastname,

        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Le format de l'email est invalide")
        String email
) {}