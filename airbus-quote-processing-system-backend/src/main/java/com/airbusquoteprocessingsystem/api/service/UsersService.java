package com.airbusquoteprocessingsystem.api.service;

import com.airbusquoteprocessingsystem.api.persistence.UsersStore;
import com.airbusquoteprocessingsystem.api.support.ApiSupport;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** Business logic for /api/users - generated from the API contracts. */
@Service
public class UsersService {
  private static final Logger LOG = LoggerFactory.getLogger(UsersService.class);
  private final UsersStore usersStore;

  public UsersService(UsersStore usersStore) {
    this.usersStore = usersStore;
  }

  public Map<String, Object> getMePermissions(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    return ApiSupport.map(ApiSupport.data("UsersService.getMePermissions.payload"));
  }
}
