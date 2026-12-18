package uz.pdp.group.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class GroupDto {
    private String name;
    private String courseName;
    private Integer capacity;
    private Integer studentCount;

}
