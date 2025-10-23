package spring.course.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import spring.course.data.UserEntity;
import spring.course.data.UserRepository;
import spring.course.mappers.EntityMapper;
import spring.course.model.UserModel;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {


    private final TimeService timeService;
    private final UserRepository userRepository;
    private final EntityMapper<UserEntity, UserModel> entityMapper;

    public UserServiceImpl(TimeService timeService, UserRepository userRepository, EntityMapper<UserEntity, UserModel> entityMapper) {
        this.timeService = timeService;
        this.userRepository = userRepository;
        this.entityMapper = entityMapper;
    }

    public UserModel getUser(String userName) {
        return entityMapper.map(userRepository.findByFirstName(userName));
    }

    public void addUser(UserModel user) {
        user.setCreationTime(timeService.getCurrentTime("Amsterdam"));
        userRepository.save(entityMapper.reverseMap(user));
    }

    @Transactional
    public void deleteUser(String userName) {
        userRepository.deleteByFirstName(userName);
    }
}
