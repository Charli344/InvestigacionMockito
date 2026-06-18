package ucr.ac.cr.Mockito;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ucr.ac.cr.Mockito.model.User;
import ucr.ac.cr.Mockito.model.dto.UserDTO;
import ucr.ac.cr.Mockito.repository.UserJpaRepository;
import ucr.ac.cr.Mockito.service.UserService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserJpaRepository repository;

    @InjectMocks
    private UserService service;

    // Verifica que un usuario nuevo se registre correctamente cuando el correo no existe.
    // Tambien comprueba que el repositorio ejecute existsByEmail() y save().
    @Test
    void addUserCorrectamente() {
        UserDTO userDTO = new UserDTO(
                "Charlie",
                "charlie@gmail.com",
                "Charlie2004!",
                "Admin"
        );

        User user = new User(
                1,
                "Charlie",
                "charlie@gmail.com",
                "Charlie2004!",
                "Admin"
        );

        when(repository.existsByEmail(userDTO.getEmail())).thenReturn(false);

        when(repository.save(any(User.class))).thenReturn(user);

        User resultado = service.add(userDTO);
        assertNotNull(resultado);
        assertEquals("Charlie", resultado.getName());

        verify(repository).existsByEmail(userDTO.getEmail());
        verify(repository).save(any(User.class));
    }

    // Verifica que el sistema impida registrar un usuario cuando el correo ya esta registrado.
    // Ademas confirma que el metodo save() nunca sea ejecutado.
    @Test
    void addUserCorreoExistente() {

        UserDTO userDTO = new UserDTO(
                "Charlie",
                "charlie@gmail.com",
                "charlie2004!",
                "Admin"
        );

        when(repository.existsByEmail(userDTO.getEmail())).thenReturn(true);

        User resultado = service.add(userDTO);

        assertNull(resultado);

        verify(repository).existsByEmail(userDTO.getEmail());
        verify(repository, never()).save(any(User.class));
    }
}