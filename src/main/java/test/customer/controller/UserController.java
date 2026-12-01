package test.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import test.customer.model.entity.Users;
import test.customer.service.UsersService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    UsersService userService;
    @GetMapping("/{id}")
    public ResponseEntity<Users> findUserById(@PathVariable("id") Long id) {
        Users users = userService.findById(id);
        if (users == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/list/search")
    public ResponseEntity<List<Users>> findListByNameEmailIsActive(@RequestParam(required=false) String name,
                                                                   @RequestParam(required=false, defaultValue="") String email,
                                                                    @RequestParam(required=false, defaultValue="true") Boolean isActive) {
        List<Users> list = userService.findListByNameEmailIsActive(name, email, isActive);
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
