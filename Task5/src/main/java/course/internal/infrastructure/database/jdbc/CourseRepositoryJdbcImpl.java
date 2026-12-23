package course.internal.infrastructure.database.jdbc;

import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepositoryJdbcImpl implements CourseRepository {
    private static final String SQL_FIND_ALL = "select * from course order by id";
    private static final String SQL_FIND_BY_ID = "select * from course where id = ?";
    private static final String SQL_INSERT = "insert into course(title, description, teacher) values (?, ?, ?)";

    private final JdbcTemplate jdbcTemplate;

    public CourseRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Course> rowMapper = (row, rowNumber) -> new Course(
            row.getInt("id"),
            row.getString("title"),
            row.getString("description"),
            row.getString("teacher")
    );

    @Override
    public List<Course> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, rowMapper);
    }

    @Override
    public Optional<Course> findById(Integer id) {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(SQL_FIND_BY_ID, rowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public void save(Course course) {
        jdbcTemplate.update(SQL_INSERT, course.getTitle(), course.getDescription(), course.getTeacher());
    }
}
