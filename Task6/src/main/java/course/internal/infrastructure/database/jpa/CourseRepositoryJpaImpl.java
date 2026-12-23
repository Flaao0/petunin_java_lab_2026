package course.internal.infrastructure.database.jpa;

import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepositoryJpaImpl implements CourseRepository {
    private final EntityManager entityManager;

    public CourseRepositoryJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Course> findAll() {
        return entityManager.createQuery(
                "select c from Course c left join fetch c.lessons order by c.id", Course.class)
                .getResultList();
    }

    @Override
    public Optional<Course> findById(Integer id) {
        return Optional.ofNullable(entityManager.find(Course.class, id));
    }

    @Override
    @Transactional
    public void save(Course course) {
        entityManager.persist(course);
    }
}
