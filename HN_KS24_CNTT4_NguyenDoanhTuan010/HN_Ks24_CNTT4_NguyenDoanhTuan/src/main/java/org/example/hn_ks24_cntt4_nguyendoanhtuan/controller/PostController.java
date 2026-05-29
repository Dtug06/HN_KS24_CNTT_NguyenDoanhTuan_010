package org.example.hn_ks24_cntt4_nguyendoanhtuan.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.PostDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.PostsDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.entity.Post;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Controller
@RestController
@RequestMapping("/api/v1/posts")
public class PostController {
    private final PostService postService;

    @GetMapping
    public ResponseEntity<List<Post>> getAllPost(){
        return ResponseEntity.ok(postService.getAll());
    }

    @PostMapping
    public ResponseEntity<Post> addPost(@Valid @RequestBody PostsDTO DTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.add(DTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> putPost(@Valid @PathVariable Long id ,@RequestBody PostsDTO DTO){
        return ResponseEntity.ok(postService.update(id,DTO));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Post> patchPost(@Valid @PathVariable Long id,@RequestBody PostDTO DTO){
        return ResponseEntity.ok(postService.updatePatch(id,DTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Post> delete(@PathVariable Long id){
       postService.delete(id);
       return ResponseEntity.noContent().build();
    }
}
