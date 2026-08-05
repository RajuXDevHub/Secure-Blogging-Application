package com.blog.Repository;

import com.blog.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Post , Integer> {
}
