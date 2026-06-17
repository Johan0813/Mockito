package mockito.Service;

import mockito.Model.User;
import mockito.Model.UserDTO;
import mockito.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserDTO saveUser(User user){
        Optional<User> opt=this.userRepository.findById(user.getId());
        if (opt.isPresent()){
            return null;
        }
        return this.convertUserDTO(this.userRepository.save(user));
    }

    public List<UserDTO> findAll (){
        return this.convertListDTO(userRepository.findAll());
    }
    public UserDTO findByIDUser (Integer id){
        Optional <User> optional= this.userRepository.findById(id);
        if (optional.isPresent()){
            return this.convertUserDTO(optional.get());
        }
        return null;
    }
    public void deleteUser (Integer id){
        this.userRepository.deleteById(id);
    }

    public UserDTO editUser(Integer id, User userEdit){

        Optional<User> userOp = this.userRepository.findById(id);

        if(userOp.isPresent()){

            User user = userOp.get();

            user.setName(userEdit.getName());
            user.setEmail(userEdit.getEmail());

            return this.convertUserDTO(this.userRepository.save(user));
        }

        return null;
    }

    public List<UserDTO> findByName(String name){
        return this.convertListDTO(this.userRepository.findByName(name));
    }

    public List<UserDTO> findByRol (String rol){
        return this.convertListDTO(this.userRepository.findByRol(rol));

    }

    public List<User> findAllByOrderByNameAsc(){
        return this.userRepository.findAllByOrderByNameAsc();
    }

    public List <User> buscarRoles (String rol){
        return this.userRepository.buscarRol(rol);
    }

    public User findByEmailAndPassword(String email, String password){
        return this.userRepository.findByEmailAndPassword(email, password);
    }

    public User login (String email, String password){
        return this.userRepository.verificarCredenciales(email, password);
    }


    public UserDTO convertUserDTO(User user){
        UserDTO dto=new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public List<UserDTO> convertListDTO(List <User> listUser){
        List<UserDTO> listDTO= new ArrayList<>();
        for (User user : listUser){
            listDTO.add(this.convertUserDTO(user));
        }
        return listDTO;
    }
}


