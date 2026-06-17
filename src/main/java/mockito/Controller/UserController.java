package mockito.Controller;

import mockito.Model.LoginDTO;
import mockito.Model.User;
import mockito.Model.UserDTO;
import mockito.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

public class UserController {
    @Autowired

    private UserService service;

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(this.service.findAll());
    }

    @PostMapping("/save")

    public ResponseEntity<?> saveUser(@Validated @RequestBody User user, BindingResult result) {
        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError error : result.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }
        UserDTO dto = this.service.saveUser(user);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El usuario con el id indicado ya se encuentra registrado");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> findByName(@PathVariable String name) {
        if (this.service.findByName(name).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("El nombre no se encuentra registrado");

        }

        return ResponseEntity.ok(this.service.findByName(name));
    }

    @GetMapping("/rol/{rol}")
    public ResponseEntity<?> findByRol(@PathVariable String rol) {
        if (this.service.findByRol(rol).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("El nombre no se encuentra registrado");

        }

        return ResponseEntity.ok(this.service.findByRol(rol));
    }

    @GetMapping("/order")

    public ResponseEntity<?> findAllByOrderByNameAsc() {
        return ResponseEntity.ok(this.service.findAllByOrderByNameAsc());
    }

    @GetMapping("/list-rol/{rol}")

    public ResponseEntity<?> buscarRoles(@PathVariable String rol) {
        return ResponseEntity.ok(this.service.buscarRoles(rol));
    }

    @GetMapping("/{email}/{password}")

    public ResponseEntity<?> findByEmailAndPassword(@PathVariable String email, @PathVariable String password) {
        return ResponseEntity.ok(this.service.findByEmailAndPassword(email, password));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {

        User user = this.service.login(
                loginDTO.getEmail(),
                loginDTO.getPassword()
        );

        if (user == null) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciales incorrectas");

        }

        return ResponseEntity.ok(user
        );

    }
    @DeleteMapping("/delete/{id}")

    public ResponseEntity<?> delete_user(@PathVariable Integer id){

        UserDTO userDTO = this.service.findByIDUser(id);

        if(userDTO == null){

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();

        }

        this.service.deleteUser(id);

        return ResponseEntity
                .noContent()
                .build();

    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editUser(@PathVariable Integer id, @RequestBody User user) {

        UserDTO dto = this.service.editUser(id, user);

        if(dto == null){

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("El usuario no existe");
        }

        return ResponseEntity.ok(dto);
    }
}

