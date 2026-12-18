package uz.pdp.group.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Group {
    private Integer id;
    private String name;
    private String courseName;
    private Integer capacity;
    private Integer studentCount;
    private String image;
}
