package via.pro3.slaughterhouse.registration;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class AnimalRepository {
  private final JdbcTemplate jdbc;

  public AnimalRepository(JdbcTemplate jdbc) {
    this.jdbc = jdbc;
  }

  public void createTableIfNotExists() {
    // Make sure schema exists and is active for this connection
    jdbc.execute("CREATE SCHEMA IF NOT EXISTS public");
    jdbc.execute("SET search_path TO public");

    jdbc.execute(
        "CREATE TABLE IF NOT EXISTS public.animal_registration(" +
            "  id SERIAL PRIMARY KEY," +
            "  date DATE NOT NULL," +
            "  weight INT NOT NULL," +
            "  registration_number VARCHAR(64) NOT NULL," +
            "  origin VARCHAR(128) NOT NULL" +
            ")"
    );
    jdbc.execute("CREATE INDEX IF NOT EXISTS idx_animal_date ON public.animal_registration(date)");
    jdbc.execute("CREATE INDEX IF NOT EXISTS idx_animal_origin ON public.animal_registration(origin)");
    jdbc.execute("CREATE UNIQUE INDEX IF NOT EXISTS idx_animal_regno ON public.animal_registration(registration_number)");
  }

  public AnimalRegistration save(AnimalRegistration ar) {
    jdbc.update(
        "INSERT INTO public.animal_registration(date, weight, registration_number, origin) VALUES (?,?,?,?)",
        ar.date(), ar.weight(), ar.registrationNumber(), ar.origin()
    );
    return ar;
  }

  public Optional<AnimalRegistration> findByRegistrationNumber(String reg) {
    List<AnimalRegistration> list = jdbc.query(
        "SELECT date, weight, registration_number, origin " +
            "FROM public.animal_registration WHERE registration_number = ?",
        mapper, reg
    );
    return list.stream().findFirst();
  }

  public List<AnimalRegistration> findByDate(LocalDate date) {
    return jdbc.query(
        "SELECT date, weight, registration_number, origin " +
            "FROM public.animal_registration WHERE date = ?",
        mapper, date
    );
  }

  public List<AnimalRegistration> findByOrigin(String origin) {
    return jdbc.query(
        "SELECT date, weight, registration_number, origin " +
            "FROM public.animal_registration WHERE origin = ?",
        mapper, origin
    );
  }

  private final RowMapper<AnimalRegistration> mapper = new RowMapper<>() {
    @Override
    public AnimalRegistration mapRow(ResultSet rs, int rowNum) throws SQLException {
      return new AnimalRegistration(
          rs.getDate("date").toLocalDate(),
          rs.getInt("weight"),
          rs.getString("registration_number"),
          rs.getString("origin")
      );
    }
  };
}
