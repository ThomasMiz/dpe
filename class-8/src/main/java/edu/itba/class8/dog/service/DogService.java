package edu.itba.class8.dog.service;

import edu.itba.class8.dogs.domain.Dog;
import edu.itba.class8.dogs.domain.DogRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class DogService {
    private final AtomicLong idCounter = new AtomicLong();
    private final Map<Long, Dog> dogs = new ConcurrentHashMap<>();

    public List<Dog> getAllDogs() {
        return dogs.values().stream().toList();
    }

    public Optional<Dog> getDogById(Long dogId) {
        return Optional.ofNullable(dogs.get(dogId));
    }

    public Dog createDog(DogRequest dogRequest) {
        long id = idCounter.incrementAndGet();
        Dog dog = new Dog().id(id).breed(dogRequest.getBreed()).name(dogRequest.getName());
        dog.setAge(dogRequest.getAge());
        dogs.put(id, dog);
        return dog;
    }

    public Dog updateOrCreateDog(Long dogId, DogRequest dogRequest) {
        Dog dog = dogs.computeIfAbsent(dogId, id -> new Dog().id(id));
        dog.setBreed(dogRequest.getBreed());
        dog.setName(dogRequest.getName());
        dog.setAge(dogRequest.getAge());
        return dog;
    }

    public boolean deleteDogById(Long dogId) {
        return dogs.remove(dogId) != null;
    }
}
