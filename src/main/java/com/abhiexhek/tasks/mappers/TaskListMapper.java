package com.abhiexhek.tasks.mappers;

import com.abhiexhek.tasks.domain.dto.TaskDto;
import com.abhiexhek.tasks.domain.dto.TaskListDto;
import com.abhiexhek.tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
}
