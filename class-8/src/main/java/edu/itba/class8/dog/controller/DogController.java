package edu.itba.class8.dog.controller;

import java.util.List;

import edu.itba.class8.dog.api.DogsApi;
import edu.itba.class8.dogs.domain.Dog;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DogController implements DogsApi {

  @Override
  @RequestMapping("/dogs")
  public ResponseEntity<List<Dog>> getAllDogs() {
    return ResponseEntity.ok(List.of(new Dog("Bubi", "Pitbull")));
  }
}
