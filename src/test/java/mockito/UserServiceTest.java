package mockito;

import mockito.Model.User;
import mockito.Model.UserDTO;
import mockito.Repository.UserRepository;

import mockito.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
        // Aquí preparo un usuario de prueba que voy a utilizar en los demás métodos.
    void setUp() {

        user = new User(1, "Johan", "johan@gmail.com", "123", "Admin");

    }

    @Test
        // Verifico que un usuario nuevo se guarde correctamente.
    void saveUserCorrectamente() {

        when(userRepository.findById(1)).thenReturn(Optional.empty());

        when(userRepository.save(user)).thenReturn(user);

        UserDTO resultado = userService.saveUser(user);

        assertNotNull(resultado);

        assertEquals("Johan", resultado.getName());

        verify(userRepository).findById(1);

        verify(userRepository).save(user);

    }

    @Test
        // Verifico qué sucede cuando intento guardar un usuario que ya existe.
    void saveUserYaExiste() {

        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        UserDTO resultado = userService.saveUser(user);

        assertNull(resultado);

        verify(userRepository).findById(1);

        verify(userRepository, never()).save(any(User.class));

    }

    @Test
        // Verifico que el sistema pueda obtener todos los usuarios registrados.
    void findAllCorrectamente() {

        List<User> usuarios = List.of(
                user, new User(2, "Maria", "maria@gmail.com", "456", "Cliente")
        );

        when(userRepository.findAll()).thenReturn(usuarios);

        List<UserDTO> resultado = userService.findAll();

        assertEquals(2, resultado.size());

        verify(userRepository).findAll();

    }

    @Test
        // Verifico que un usuario se elimine correctamente.
    void deleteUserCorrectamente() {

        userService.deleteUser(1);

        verify(userRepository).deleteById(1);

    }

    @Test
        // Verifico que el sistema maneje un error si ocurre un problema al iniciar sesión.
    void loginConExcepcion() {

        when(userRepository.verificarCredenciales("johan@gmail.com", "123")).thenThrow(new RuntimeException("Error de conexión"));

        assertThrows(RuntimeException.class, () -> userService.login("johan@gmail.com", "123"));

    }

}