package org.example.hn_ks24_cntt4_nguyendoanhtuan.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.entity.Status;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostDTO {
    private Long id;

    private String username;

    private String content;

    private Integer likes;

    private Status status;

    private boolean is_deleted;
}
