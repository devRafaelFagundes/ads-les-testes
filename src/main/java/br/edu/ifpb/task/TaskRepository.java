package br.edu.ifpb.task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatusOrderByPriorityDescCreatedAtDesc(TaskStatus status);

    @Query("select t from Task t where " +
            "(:status is null or t.status = :status) and " +
            "(lower(t.title) like lower(concat('%', :text, '%')) or " +
            "lower(coalesce(t.description, '')) like lower(concat('%', :text, '%'))) " +
            "order by t.priority desc, t.createdAt desc")
    List<Task> search(@Param("text") String text, @Param("status") TaskStatus status);
}
