package io.dev_rafael01.agendadortarefa.infrastruture.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.dev_rafael01.agendadortarefa.infrastruture.enuns.StatusNotificacaoEnum;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document("tarefa")
public class TarefasEntity {

    @Id
    private String id;
    private String nomeTarefa;
    private String descricao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataDoEvento;
    private String emailUsuario;
    private LocalDateTime dataAgendamento;
    private StatusNotificacaoEnum statusNotificacaoEnum;

}
