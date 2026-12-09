package io.dev_rafael01.agendadortarefa.business.mapper;

import io.dev_rafael01.agendadortarefa.business.dtos.TarefasDTO;
import io.dev_rafael01.agendadortarefa.infrastruture.entity.TarefasEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefasConverte {

    TarefasEntity paraTarefaEntity(TarefasDTO dto);

    TarefasDTO paraTarefaDTO(TarefasEntity entity);


}
