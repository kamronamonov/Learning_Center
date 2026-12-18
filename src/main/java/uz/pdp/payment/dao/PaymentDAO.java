package uz.pdp.payment.dao;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.*;
import uz.pdp.payment.entity.PaymentType;
import uz.pdp.payment.excetption.InvalidPaymentAmountException;
import uz.pdp.payment.entity.Payment;
import java.sql.Types;
import java.util.List;

public class PaymentDAO {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public PaymentDAO(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    public void savePayment(Payment payment) {
        if (payment.getAmount() < 0) {
            throw new InvalidPaymentAmountException();
        }
        var sql = "insert into payments(student_name, amount, payment_type, date, reseipt, gen_name)" +
                " values(:studentName, :amount, :type, :date, :reseipt, :genName)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("studentName", payment.getStudentName())
                .addValue("amount", payment.getAmount())
                .addValue(
                        "type", payment.getType().name(), Types.VARCHAR
                        // enum class -> DB da enum toyifadagi type ni o'qiy olmas edi
                        // shu sababdan types.varchar qo'yib ketildi
                )
                .addValue("date", payment.getDate())
                .addValue("reseipt", payment.getReseipt())
                .addValue("genName", payment.getGenName());
        namedParameterJdbcTemplate.update(sql, params);
    }



    public List<Payment> findAllPayment() {
        var sql = "select id, student_name, amount, payment_type, date, reseipt, gen_name from payments";
        return namedParameterJdbcTemplate.query(sql, (rs, i) -> Payment.builder()
                .id(rs.getInt("id"))
                .studentName(rs.getString("student_name"))
                .amount(rs.getDouble("amount"))
                .type(PaymentType.valueOf(rs.getString("payment_type")))
                .date(rs.getDate("date").toLocalDate())
                .reseipt(rs.getString("reseipt"))
                .genName(rs.getString("gen_name"))
                .build());
    }

    public Payment findByOrgName(String reseipt) {
        var sql = "select * from payments where reseipt = :reseipt limit 1";
        MapSqlParameterSource params = new MapSqlParameterSource("reseipt", reseipt);
        BeanPropertyRowMapper<Payment> rowMapper = BeanPropertyRowMapper.newInstance(Payment.class);
        List<Payment> payments = namedParameterJdbcTemplate.query(sql, params, rowMapper);
        return payments.stream()
                .filter(payment -> reseipt.equals(payment.getReseipt()))
                .findFirst()
                .orElse(null);
    }

    public Payment findByID(int id) {
        String sql = "select * from payments where id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);
        BeanPropertyRowMapper<Payment> rowMapper = BeanPropertyRowMapper.newInstance(Payment.class);
        List<Payment> list = namedParameterJdbcTemplate.query(sql, params, rowMapper);
        return list.stream().findFirst().orElse(null);
    }


    public List<Payment> findPaymentByType(PaymentType type) {
        var sql = "select * from payments where payment_type = :type";
        MapSqlParameterSource params = new MapSqlParameterSource("type", type.name());
        return namedParameterJdbcTemplate.query(sql, params, (rs, i) -> Payment.builder()
                .id(rs.getInt("id"))
                .studentName(rs.getString("student_name"))
                .amount(rs.getDouble("amount"))
                .type(PaymentType.valueOf(rs.getString("payment_type")))
                .date(rs.getDate("date").toLocalDate())
                .reseipt(rs.getString("reseipt"))
                .genName(rs.getString("gen_name"))
                .build());
    }

    public double getTotal(PaymentType type) {
        var sql = "select sum(amount) from payments where payment_type = :type";
        MapSqlParameterSource params = new MapSqlParameterSource("type", type.name());
        return namedParameterJdbcTemplate.queryForObject(sql, params, Double.class);
    }
    public double getTotal() {
        var sql = "select sum(amount) from payments";
        MapSqlParameterSource params = new MapSqlParameterSource();
        return namedParameterJdbcTemplate.queryForObject(sql, params, Double.class);
    }

}

