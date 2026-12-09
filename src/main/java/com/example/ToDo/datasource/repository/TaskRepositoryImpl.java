package com.example.ToDo.datasource.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;

import com.example.ToDo.datasource.mapper.TaskDatasourceMapper;
import com.example.ToDo.datasource.model.TaskEntity;
import com.example.ToDo.domain.model.StatusTask;
import com.example.ToDo.domain.model.Task;
import com.example.ToDo.domain.repository.TaskRepository;

@Repository 
public class TaskRepositoryImpl implements TaskRepository {
    private final JpaTaskRepository jpaTaskRepository;

    public TaskRepositoryImpl(JpaTaskRepository jpaTaskRepository) {
        this.jpaTaskRepository = jpaTaskRepository;
    }

    @Override
    public Task save(Task task) {
        TaskEntity taskEntity = jpaTaskRepository.save(TaskDatasourceMapper.toEntity(task));
        return TaskDatasourceMapper.toDomain(taskEntity);
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return jpaTaskRepository.findById(id).map(TaskDatasourceMapper::toDomain);
    }

    @Override
    public Page<Task> findAll(StatusTask status, Pageable pageable) {
        Specification<TaskEntity> spec = (root, query, cb) -> {
            if (status == null) return cb.conjunction();
            return cb.equal(root.get("status"), status);
        };

        return jpaTaskRepository.findAll(spec, pageable).map(TaskDatasourceMapper::toDomain);
    }


    @Override
    public void deleteById(UUID id) {
        jpaTaskRepository.deleteById(id);
    }

}
