package com.Note.controller;


import com.Note.model.Tag;
import com.Note.service.ITagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {

    @Autowired
    private ITagService tagService;



    @PostMapping("/crear")
    public ResponseEntity<Tag> crearTag(@RequestBody Tag tag) {
        return ResponseEntity.ok(tagService.crearTag(tag));
    }

    @GetMapping
    public ResponseEntity<List<Tag>> listarTags() {
        return ResponseEntity.ok(tagService.listarTags());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tag> buscarTagPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tagService.buscarTagPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTag(@PathVariable Long id) {
        tagService.eliminarTag(id);
        return ResponseEntity.noContent().build();
    }

}
