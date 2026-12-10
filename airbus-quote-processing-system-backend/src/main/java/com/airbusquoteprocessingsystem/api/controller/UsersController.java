package com.airbusquoteprocessingsystem.api.controller;

import com.airbusquoteprocessingsystem.api.service.UsersService;
import com.airbusquoteprocessingsystem.api.support.ApiSupport;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartHttpServletRequest;

/** HTTP routes for /api/users - generated from the API contracts. */
@RestController
public class UsersController {
  private final UsersService usersService;

  public UsersController(UsersService usersService) {
    this.usersService = usersService;
  }

  @GetMapping("/api/v1/users/me/permissions")
  public ResponseEntity<Object> getMePermissions(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(usersService.getMePermissions(Map.of(), params, query), false);
  }
}
