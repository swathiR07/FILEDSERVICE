package com.examly.springapp.service;

import com.examly.springapp.model.Comment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private static final List<Comment> comments = new ArrayList<>();

    @Override
    public Comment addComment(Comment comment) {
        comment.setId(1L);
        comments.add(comment);
        return comment;
    }

    @Override
    public List<Comment> getAllComments() {
        return comments;
    }
}
