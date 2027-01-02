package com.siase.task.service.impl;

import com.siase.task.entity.ProjectMember;
import com.siase.task.enums.ProjectRole;
import com.siase.task.repository.ProjectMemberRepository;
import com.siase.task.repository.UserRepository;
import com.siase.task.service.IProjectAccessService;
import com.siase.task.shared.exception.ProjectNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProjectAccessService implements IProjectAccessService {
    private final ProjectMemberRepository projectMemberRepository;
    @Override
    public ProjectMember requireMember(Long projectId, Long userId) {
        return projectMemberRepository.findByProjectIdAndUserId(projectId,userId).orElseThrow(
                ()->new ProjectNotFoundException(projectId)
        );
    }

    @Override
    public ProjectMember requireOwner(Long projectId, Long userId) {
        ProjectMember member = requireMember(projectId, userId);
        if(member.getRole()!= ProjectRole.OWNER){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only the owner can perform this action");
        }
        return member;
    }

//    @Override
//    public ProjectMember requireOwnerOrAssignee(Long projectId, Long userId) {
//        projectMemberRepository.findByProjectIdAndUserId(projectId,userId).orElseThrow(
//                ()->new ProjectNotFoundException(projectId)
//        ).getRole();
//        return null;
//    }
}
