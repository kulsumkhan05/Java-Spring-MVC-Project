package com.sms.controller;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }

    @PostMapping("/processLogin")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               HttpSession session){

        if(username.equals("admin") && password.equals("admin123")){
            session.setAttribute("user", username);
            return "redirect:/dashboard";
        }
        return "login";
    }

  @GetMapping("/logout")
public String logout(HttpServletRequest request,
                     HttpServletResponse response) {

    HttpSession session = request.getSession(false);

    if (session != null) {
        session.invalidate();
    }

    Cookie cookie = new Cookie("JSESSIONID", null);
    cookie.setMaxAge(0);
    cookie.setPath(request.getContextPath());
    response.addCookie(cookie);

    return "login";  // NOT redirect
}
}