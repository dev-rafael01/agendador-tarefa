package io.dev_rafael01.agendadortarefa.infrastruture.repository;

import io.dev_rafael01.agendadortarefa.infrastruture.entity.TarefasEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefasRepository extends MongoRepository<TarefasEntity, String> {
}
