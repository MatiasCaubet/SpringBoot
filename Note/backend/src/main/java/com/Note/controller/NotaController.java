package com.Note.controller;


import com.Note.model.Nota;
import com.Note.service.INotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notas")
public class NotaController {

    @Autowired
    private INotaService notaService;

    @PostMapping("/crear")
    public ResponseEntity<Nota> crearNota(@RequestBody Nota nota){
        return ResponseEntity.ok().body(notaService.crearNota(nota));
    }

    @GetMapping
    public ResponseEntity<List<Nota>> listarNotas(@RequestParam(required = false) Boolean archivada) {
        if (archivada == null) {
            return ResponseEntity.ok(notaService.listarNotas());
        }
        return ResponseEntity.ok(archivada? notaService.listarNotasArchivadas(): notaService.listarNotasActivas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Nota> buscarNotaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(notaService.buscarNotaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Nota> editarNota(@PathVariable Long id, @RequestBody Nota nota) {
        return ResponseEntity.ok(notaService.editarNota(id, nota));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarNota(@PathVariable Long id) {
        notaService.eliminarNota(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/archivar")
    public ResponseEntity<Nota> archivarNota(@PathVariable Long id) {
        return ResponseEntity.ok(notaService.archivarNota(id));
    }

    @PatchMapping("/{id}/desarchivar")
    public ResponseEntity<Nota> desarchivarNota(@PathVariable Long id) {
        return ResponseEntity.ok(notaService.desarchivarNota(id));
    }

    @PostMapping("/{noteId}/tags/{idTag}")
    public ResponseEntity<Nota> agregarTagANota(@PathVariable Long noteId, @PathVariable Long idTag) {
        return ResponseEntity.ok(notaService.agregarTagANota(noteId, idTag));
    }

    @DeleteMapping("/{noteId}/tags/{idTag}")
    public ResponseEntity<Nota> quitarTagDeNota(@PathVariable Long noteId, @PathVariable Long idTag) {
        return ResponseEntity.ok(notaService.quitarTagDeNota(noteId, idTag));
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<Nota>> filtrarPorTag(@RequestParam String tag, @RequestParam(required = false) Boolean archivada) {
        return ResponseEntity.ok(notaService.filtrarNotasPorTag(tag, archivada));
    }

}
