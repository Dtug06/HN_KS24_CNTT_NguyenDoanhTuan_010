package org.example.hn_ks24_cntt4_nguyendoanhtuan.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.entity.Status;
@Data
@NoArgsConstructor
public class PostsDTO {
    @NotBlank(message = "Cot nay khong duoc de trong")
    private String username;
    @NotBlank(message = "Cot nay khong duoc de trong")
    private String content;
    @Min(value = 0,message = "Like phai hon hon hoac bang 0")
    private Integer likes;

    private Status status;

    private boolean is_deleted;
}
