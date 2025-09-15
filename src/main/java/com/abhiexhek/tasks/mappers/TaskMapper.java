package com.abhiexhek.tasks.mappers;

import com.abhiexhek.tasks.domain.dto.TaskDto;
import com.abhiexhek.tasks.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);

}
