package com.aldrichsystems.canciones.repository;

import com.aldrichsystems.canciones.entidad.Cancion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CancionRepository extends MongoRepository<Cancion, String> {
}
