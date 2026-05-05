package com.example.Product.service;

import com.example.Product.entity.Idea;
import com.example.Product.entity.User;
import com.example.Product.repository.IdeaRepository;
import com.example.Product.repository.UserRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.util.List;

@Service
public class IdeaService {

    @Autowired
    private IdeaRepository ideaRepository;

    @Autowired
    private UserRespository userRepository;

    @Autowired
    private FileService fileService;

    public Idea saveIdea(String title, String description, MultipartFile image, String username) throws IOException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        String fileName = fileService.saveFile(image);
        String fileUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/uploads/")
                .path(fileName)
                .toUriString();

        Idea idea = new Idea();
        idea.setTitle(title);
        idea.setDescription(description);
        idea.setImageUrl(fileUrl);
        idea.setUser(user);

        return ideaRepository.save(idea);
    }

    public org.springframework.data.domain.Page<Idea> getAllIdeas(int page, int size) {
        return ideaRepository.findAll(org.springframework.data.domain.PageRequest.of(page, size));
    }
}
