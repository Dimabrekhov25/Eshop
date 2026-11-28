package api.catalog;

import api.catalog.dto.CollectionRequest;
import jakarta.validation.Valid;
import org.application.catalog.command.collection.CreateCollectionCommand;
import org.application.catalog.command.collection.UpdateCollectionCommand;
import org.application.catalog.dto.collection.CollectionResult;
import org.application.catalog.service.CollectionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/collections")
public class CollectionController {

    private final CollectionService collectionService;

    public CollectionController(CollectionService collectionService) {
        this.collectionService = collectionService;
    }

    @GetMapping
    public List<CollectionResult> findAll() {
        return collectionService.findAll();
    }

    // публичная страница коллекции: по слагу (SEO)
    @GetMapping("/{slug}")
    public CollectionResult findBySlug(@PathVariable String slug) {
        return collectionService.findBySlug(slug);
    }

    @PostMapping
    public ResponseEntity<CollectionResult> create(@Valid @RequestBody CollectionRequest request) {
        CollectionResult result = collectionService.create(new CreateCollectionCommand(
                request.name(), request.slug(), request.story(), request.imageUrl(), request.archived()));
        return ResponseEntity
                .created(URI.create("/api/collections/" + result.slug()))
                .body(result);
    }

    // изменение и удаление: по id (он не меняется, в отличие от слага)
    @PutMapping("/{id}")
    public CollectionResult update(@PathVariable UUID id, @Valid @RequestBody CollectionRequest request) {
        return collectionService.update(new UpdateCollectionCommand(
                id, request.name(), request.slug(), request.story(), request.imageUrl(), request.archived()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        collectionService.delete(id);
    }
}
