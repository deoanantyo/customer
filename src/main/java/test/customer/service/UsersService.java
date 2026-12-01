package test.customer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import test.customer.model.entity.Users;
import test.customer.repository.UsersRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UsersService {
    @Autowired
    UsersRepository usersRepository;

    public Users findById(Long id){
        Optional<Users> optUl = usersRepository.findById(id);
        return optUl.orElse(null);
    }

    public List<Users> findListByNameEmailIsActive(String name, String email, Boolean isActive){
        List<Users> list = usersRepository.queryFindUsersByEmailAndIsActive(email, isActive);
        if(name != null) {
            if (!name.isEmpty()) {
                list = list.stream().filter(u -> u.getName().toLowerCase().contains(name.toLowerCase())).toList();
            }
        }
        return list;
    }
}
