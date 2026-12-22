package course.internal.infrastructure.database.jdbc;

import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CourseRepositoryJdbcImpl implements CourseRepository {
    private static final String SQL_FIND_ALL = "select * from course order by id";
    private static final String SQL_FIND_BY_ID = "select * from course where id = ?";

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
    public Course findById(Integer id) {
        try {
            return jdbcTemplate.queryForObject(SQL_FIND_BY_ID, rowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
