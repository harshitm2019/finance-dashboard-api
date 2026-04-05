package in.finance.dashboard.service;

import in.finance.dashboard.dto.UserDto;
import in.finance.dashboard.entity.User;

import java.util.List;

public interface UserService {

    User createUser(UserDto userDto);

    List<User> getAllUsers();

    User getUserByEmail(String email);


}
