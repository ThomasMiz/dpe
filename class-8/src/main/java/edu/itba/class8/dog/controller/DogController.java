package edu.itba.class8.dog.controller;

import edu.itba.class8.dog.api.DogsApi;
import edu.itba.class8.dog.service.DogService;
import edu.itba.class8.dogs.domain.Dog;
import edu.itba.class8.dogs.domain.DogRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class DogController implements DogsApi {
    private final DogService dogService;

    @Override
    public ResponseEntity<List<Dog>> getAllDogs() {
        List<Dog> dogs = dogService.getAllDogs();
        return ResponseEntity.ok(dogs);
    }

    @Override
    public ResponseEntity<Dog> getDogById(Long dogId) {
        return dogService.getDogById(dogId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Dog> createDog(DogRequest dogRequest) {
        Dog dog = dogService.createDog(dogRequest);
        return ResponseEntity.ok(dog);
    }

    @Override
    public ResponseEntity<Dog> updateOrCreateDog(Long dogId, DogRequest dogRequest) {
        Dog dog = dogService.updateOrCreateDog(dogId, dogRequest);
        return ResponseEntity.ok(dog);
    }

    @Override
    public ResponseEntity<Void> deleteDogById(Long dogId) {
        return dogService.deleteDogById(dogId) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
