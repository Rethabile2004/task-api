package com.siase.task.dtos;

public record TaskResponseDto(Long id, String title, String description, boolean completed,Long assigneeId) {

}
