package com.siase.task.dtos;

import com.siase.task.enums.ProjectRole;

public record MemberResponseDto(Long userId, String email, ProjectRole role) {
}
