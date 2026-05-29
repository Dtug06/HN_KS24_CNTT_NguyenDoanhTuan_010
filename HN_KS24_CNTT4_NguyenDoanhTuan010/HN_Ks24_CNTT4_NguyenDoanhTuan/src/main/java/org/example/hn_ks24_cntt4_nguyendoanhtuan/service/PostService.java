package org.example.hn_ks24_cntt4_nguyendoanhtuan.service;

import lombok.RequiredArgsConstructor;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.PostDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.dto.PostsDTO;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.entity.Post;
import org.example.hn_ks24_cntt4_nguyendoanhtuan.repository.PostRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    //lay tat ca
    public List<Post> getAll(){
        return postRepository.findAll();
    }
    //luu
    public Post add(PostsDTO DTO){
        Post newPost=new Post(null,DTO.getUsername(), DTO.getContent(),DTO.getLikes(),DTO.getStatus(),false);
        return postRepository.save(newPost);
    }
    //update 1 phan
    public Post update(Long id,PostsDTO DTO){
      return postRepository.findById(id)
                .map(p->{
                    p.setUsername(DTO.getUsername());
                    p.setContent(DTO.getContent());
                    p.setLikes(DTO.getLikes());
                    p.setStatus(DTO.getStatus());
                    return postRepository.save(p);
                }).orElseThrow(()->new RuntimeException("Khong tim thay id"+id));
    }
    //update toan phan
    public Post updatePatch(Long id, PostDTO DTO){
        Post post=postRepository.findById(id).orElseThrow(()->new RuntimeException("Khong tim thay id"+id));
        if(DTO.getUsername() !=null && !DTO.getUsername().isBlank()){
            post.setUsername(DTO.getUsername());
        }

        if(DTO.getContent() !=null && !DTO.getContent().isBlank()){
            post.setContent(DTO.getContent());
        }

        if(DTO.getLikes() !=null && DTO.getLikes()>=0){
            post.setLikes(DTO.getLikes());
        }
        if(DTO.getStatus() !=null){
            post.setStatus(DTO.getStatus());
        }
        return postRepository.save(post);
    }
    //xoa
    public void delete(Long id){
        postRepository.deleteById(id);
    }
}
