package com.anniezhang.pantrypal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anniezhang.pantrypal.dtos.UserInfoDto;
import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.services.UserService;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody UserInfoDto userInfo) {
        return userService.signup(userInfo);
    }

    @PostMapping("/signin")
    public ResponseEntity<UserDto> signin(@RequestBody UserInfoDto userInfo, HttpSession session) {
    ResponseEntity<UserDto> response = userService.signin(userInfo);
    if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
        session.setAttribute("user", response.getBody());  
        System.out.println(response.getBody());
        return response;
    }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/signout")
    public ResponseEntity<Void> signout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok().build();
    }

    @GetMapping()
    public ResponseEntity<UserDto> currentUser(HttpSession session) {
        UserDto user = (UserDto) session.getAttribute("user");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(user);
    }
}
