package com.example.todo;

import javax.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MethodSecurityController {

    @GetMapping("/method-security/read")
    @Secured("ROLE_READ")
    public String read() {
        return "Данные доступны для роли ЧТЕНИЯ";
    }

    @GetMapping("/method-security/write")
    @RolesAllowed("ROLE_WRITE") // <-- добавили ROLE_
    public String write() {
        return "Данные доступны для роли ЗАПИСЬ";
    }

    @GetMapping("/method-security/write-or-delete")
    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    public String writeOrDelete() {
        return "Данные доступны для операций ЗАПИСЬ или УДАЛЕНИЕ";
    }

    @GetMapping("/method-security/user")
    @PreAuthorize("#username == authentication.name") // <-- заменили ручную проверку на аннотацию
    public String user(@RequestParam String username) {
        return "User data for " + username;
    }
}