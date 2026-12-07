package sn.unchk.cours.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.unchk.cours.DTO.ClientRequestDTO;
import sn.unchk.cours.DTO.ClientResponseDTO;
import sn.unchk.cours.Entity.Client;
import sn.unchk.cours.Repository.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    // CREATE
    public ClientResponseDTO saveClient(ClientRequestDTO dto) {
        if (clientRepository.existsByEmail(dto.email())) {
            throw new RuntimeException("Cet email est déjà utilisé : " + dto.email());
        }

        Client client = new Client();
        client.setFirstname(dto.firstname());
        client.setLastname(dto.lastname());
        client.setEmail(dto.email());

        Client saved = clientRepository.save(client);
        return mapToResponseDTO(saved);
    }

    // READ (Tous)
    public List<ClientResponseDTO> getAllClient() {
        return clientRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    // READ (Par ID)
    public ClientResponseDTO getClientById(Long id) {
        Client client = findEntityById(id);
        return mapToResponseDTO(client);
    }

    // UPDATE
    public ClientResponseDTO updateClient(Long id, ClientRequestDTO dto) {
        Client client = findEntityById(id);

        if (clientRepository.existsByEmailAndIdNot(dto.email(), id)) {
            throw new RuntimeException("Cet email est déjà utilisé par un autre client : " + dto.email());
        }

        client.setFirstname(dto.firstname());
        client.setLastname(dto.lastname());
        client.setEmail(dto.email());

        Client updated = clientRepository.save(client);
        return mapToResponseDTO(updated);
    }

    // DELETE
    public void deleteClient(Long id) {
        Client client = findEntityById(id);
        clientRepository.delete(client);
    }

    // Méthodes utilitaires internes
    private Client findEntityById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable avec l'id : " + id));
    }

    private ClientResponseDTO mapToResponseDTO(Client client) {
        return new ClientResponseDTO(
                client.getId(),
                client.getFirstname(),
                client.getLastname(),
                client.getEmail()
        );
    }
}