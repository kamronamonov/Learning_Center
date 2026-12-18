package uz.pdp.group.service;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.group.dto.GroupDto;
import uz.pdp.group.entity.Group;
import uz.pdp.group.exceptions.GroupNotFoundException;
import uz.pdp.group.exceptions.GroupsFullException;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class GroupService {

    private final JdbcTemplate jdbcTemplate;

    public GroupService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public void save(GroupDto groupDto, MultipartFile file) throws IOException {
        String image = null;
        if (file != null && file.isEmpty()) {
            image =
                    UUID.randomUUID() + file.getOriginalFilename()
                            .substring(file.getOriginalFilename().lastIndexOf("."));

            String folder = "C:/Users/user/Desktop/G64/Module4/Learning_Center/src/main/java/uz/pdp/group/files";
            new File(folder).mkdirs();
            file.transferTo(new File(folder, image));
        }
        var sql = "insert into groups(name,courseName,studentCount,image)" +
                "values(?,?,?,?)";
        jdbcTemplate.update(sql,
                groupDto.getName(),
                groupDto.getCourseName(),
                groupDto.getStudentCount(),
                image);
        System.out.println("Guruh qo'shildi");

    }

    public Group findById(Integer id) {
        var sql = "select * from groups where id=?";
        BeanPropertyRowMapper<Group> mapper = BeanPropertyRowMapper.newInstance(Group.class);
        List<Group> list = jdbcTemplate.query(sql, mapper,id);
        if (list.isEmpty()){
            throw new GroupNotFoundException("Group not found by given id : " + id);
        }
        return list.get(0);
    }

    public List<Group> findAll() {
        var sql = "select * from groups";
        BeanPropertyRowMapper<Group> mapper = BeanPropertyRowMapper.newInstance(Group.class);
        return jdbcTemplate.query(sql, mapper);
    }

    public void delete(Integer id) {
        findById(id);
        var sql = "delete from groups where id = ?";
        jdbcTemplate.update(sql, id);
        System.out.println("Guruh o'chirildi");
    }

    public void join(Integer id) {
        Group group = findById(id);

        if (group.getStudentCount() >= group.getCapacity()) {
            throw new GroupsFullException("Group" + group.getName() + " is full");
        }
    }


}
