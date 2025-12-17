package com.devsenior.cdiaz.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsenior.cdiaz.user.exception.UserAlreadyExistException;
import com.devsenior.cdiaz.user.exception.UserNotFoundException;
import com.devsenior.cdiaz.user.mapper.UserMapper;
import com.devsenior.cdiaz.user.model.dto.UserRequest;
import com.devsenior.cdiaz.user.model.dto.UserResponse;
import com.devsenior.cdiaz.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(
            UserRepository userRepository,
            UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponse save(UserRequest user) {
        // TODO: Validar que el request sea válido
        if(userRepository.existsByUsername(user.getUsername())){
            throw new UserAlreadyExistException();
        }

        // Convertir el request a document
        var document = userMapper.toDocument(user);

        // Almacenar el documento
        document = userRepository.save(document);

        // Convertir el documento guardado en response
        var response = userMapper.toResponse(document);

        // Devolver el response
        return response;
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());

    }

    @Override
    public UserResponse getById(String id) {
        return userRepository.findById(id)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public void delete(String id) {
        userRepository.deleteById(id);
    }

    @Override
    public UserResponse getByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new UserNotFoundException(
                        "No existe un usuario con el nombre de usuario dado"));
    }

}
