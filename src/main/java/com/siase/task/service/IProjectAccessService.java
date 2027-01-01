package com.siase.task.service;

import com.siase.task.entity.ProjectMember;

public interface IProjectAccessService {
    ProjectMember requireMember(Long projectId,Long userId);
    ProjectMember requireOwner(Long projectId,Long userId);
}
