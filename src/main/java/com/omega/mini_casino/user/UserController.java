package com.omega.mini_casino.user;


import com.omega.mini_casino.auth.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @ResponseBody
    @RequestMapping(value = "/deposit", method = RequestMethod.POST)
    public ResponseEntity deposit(HttpServletRequest request, HttpServletResponse response,
            @RequestBody RegisterRequest registrationReq) {
        return null;
    }
}
