package edu.edu_system.integration;

import static org.assertj.core.api.Assertions.assertThat;

import edu.edu_system.entity.User;
import org.junit.jupiter.api.Test;

public class UserTest extends BaseHttpTest {

  @Test
  void shouldRegisterAndGetUserById() {
    User u = registerUser("Alice", uniqueEmail("alice"), "STUDENT");

    User fetched =
        restClient
            .get()
            .uri("/api/users/{id}", u.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(User.class)
            .returnResult()
            .getResponseBody();

    assertThat(fetched).isNotNull();
    assertThat(fetched.getId()).isEqualTo(u.getId());
    assertThat(fetched.getEmail()).isEqualTo(u.getEmail());
  }
}
