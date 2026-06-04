package ua.opnu.labwork2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork2.entities.Module;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    boolean existsByCourseIdAndOrderIndex(
            Long courseId,
            Integer orderIndex);
    Module findByCourseIdAndOrderIndex(
            Long courseId,
            Integer orderIndex);
}
