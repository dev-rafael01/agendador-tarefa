package io.dev_rafael01.agendadortarefa.business.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.dev_rafael01.agendadortarefa.infrastruture.enuns.StatusNotificacaoEnum;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TarefasDTO {

    private String id;
    private String nomeTarefa;
    private String descricao;
    private LocalDateTime dataCriacao;
    @JsonFormat(shape =  JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime dataDoEvento;
    private String emailUsuario;
    private LocalDateTime dataAgendamento;
    private StatusNotificacaoEnum statusNotificacaoEnum;
}
