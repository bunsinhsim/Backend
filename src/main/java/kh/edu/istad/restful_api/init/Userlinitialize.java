package kh.edu.istad.restful_api.init;

import kh.edu.istad.restful_api.model.User;
import kh.edu.istad.restful_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class Userlinitialize implements CommandLineRunner {
    private final UserRepository userRepository;
@Override
    public void run(String ... args)throws Exception{
        if (userRepository.count()==0){
            User userEntity = new User();
            userEntity.setId(UUID.randomUUID());
            userEntity.setUserName("admind ");
            userEntity.setFullName("Administrator");
            userEntity.setPassword("wow");
            userRepository.save(userEntity);

            User userEntty2= new User();
            userEntity.setId(UUID.randomUUID());
            userEntity.setPassword("ohhlala");
            userEntity.setFullName("Editot");
            userEntity.setUserName("edit");
            userRepository.save(userEntty2);

        }
    }
}
