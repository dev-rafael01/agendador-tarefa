package io.dev_rafael01.agendadortarefa.business;

import io.dev_rafael01.agendadortarefa.business.dtos.TarefasDTO;
import io.dev_rafael01.agendadortarefa.business.mapper.TarefasConverte;
import io.dev_rafael01.agendadortarefa.infrastruture.entity.TarefasEntity;
import io.dev_rafael01.agendadortarefa.infrastruture.enuns.StatusNotificacaoEnum;
import io.dev_rafael01.agendadortarefa.infrastruture.repository.TarefasRepository;
import io.dev_rafael01.agendadortarefa.infrastruture.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasRepository tarefaRepository;
    private final TarefasConverte tarefaConverte;
    private final JwtUtil jwtUtil;

    public TarefasDTO gravarTarefa(String token, TarefasDTO dto) {
        String email = jwtUtil.extrairEmailToken(token.substring(7));

        dto.setDataCriacao(LocalDateTime.now());
        dto.setStatusNotificacaoEnum(StatusNotificacaoEnum.PENDENTE);
        dto.setEmailUsuario(email);

        TarefasEntity entity = tarefaConverte.paraTarefaEntity(dto);
        return tarefaConverte.paraTarefaDTO(tarefaRepository.save(entity));
    }




}
