package kh.edu.istad.restful_api.service.impl;

import kh.edu.istad.restful_api.dto.UserAddDto;
import kh.edu.istad.restful_api.dto.UserDto;
import kh.edu.istad.restful_api.model.User;

import kh.edu.istad.restful_api.repository.UserRepository;
import kh.edu.istad.restful_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@RequiredArgsConstructor
@Service
 public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void updateById(UUID id, UserAddDto userUpdateDto) { // Update this signature in UserService too

    }

    @Override
    public void deleteById(UUID id) {


    }

    @Override
    public UserDto getById( UUID id) {
        return userRepository.findById(id)
                .map(user -> new UserDto(user.getId(),user.getFullName()))
                .orElse(null);


    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setFullName(userAddDto.fullName());
        user.setUserName(userAddDto.fullName());
        user.setPassword(userAddDto.password());
        User saveUser = userRepository.save(user);
        return new UserDto(saveUser.getId(),saveUser.getFullName());

    }


    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserDto(user.getId(),user.getFullName()))
                .toList();


    }
}