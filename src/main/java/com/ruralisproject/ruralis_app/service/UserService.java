package com.ruralisproject.ruralis_app.service;

import com.ruralisproject.ruralis_app.dto.UserDTO;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    // Injeta o cliente Keycloak para comunicação com o servidor Keycloak
    private final Keycloak keycloak;

    // Nome do Realm onde os usuários serão criados
    private final String realmName = "ruralis-realm";

    // Método para criar um usuário a partir de um DTO (Data Transfer Object)
    public void createUser(UserDTO dto) {

        // Cria a representação do usuário que será enviado para o Keycloak
        UserRepresentation user = new UserRepresentation();
        user.setUsername(dto.getUsername());       // Define o username do usuário
        user.setEmail(dto.getEmail());             // Define o email do usuário
        user.setEmailVerified(false);             // Define se o email foi verificado
        user.setEnabled(true);                     // Usuário habilitado desde o início

        // Cria a senha do usuário
        CredentialRepresentation password = new CredentialRepresentation();
        password.setType(CredentialRepresentation.PASSWORD); // Tipo de credencial: senha
        password.setValue(dto.getPassword());                // Valor da senha
        password.setTemporary(false);                        // Não será uma senha temporária

        // Adiciona a senha ao usuário
        user.setCredentials(List.of(password));

        // Envia a solicitação de criação do usuário para o Keycloak
        keycloak.realm(realmName).users().create(user);

        // Se o DTO tiver uma role definida, adiciona essa role ao usuário
        if (dto.getRole() != null && !dto.getRole().isBlank()) {

            // Busca o usuário recém-criado pelo username para pegar seu ID
            String userId = keycloak.realm(realmName)
                    .users()
                    .search(dto.getUsername())
                    .get(0)
                    .getId();

            // Busca a representação da role no Keycloak
            RoleRepresentation role = keycloak.realm(realmName)
                    .roles()
                    .get(dto.getRole())
                    .toRepresentation();

            // Adiciona a role ao usuário no nível do Realm
            keycloak.realm(realmName)
                    .users()
                    .get(userId)
                    .roles()
                    .realmLevel()
                    .add(List.of(role));
        }

        // Imprime no console que o usuário foi criado com sucesso
        System.out.println("✅ Usuário criado: " + dto.getUsername() + " | Email: " + dto.getEmail());
    }
}
