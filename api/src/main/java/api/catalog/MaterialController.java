package api.catalog;

import api.catalog.dto.MaterialRequest;
import jakarta.validation.Valid;
import org.application.catalog.command.material.CreateMaterialCommand;
import org.application.catalog.command.material.UpdateMaterialCommand;
import org.application.catalog.dto.material.MaterialResult;
import org.application.catalog.service.MaterialService;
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
@RequestMapping("/api/materials")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping
    public List<MaterialResult> findAll() {
        return materialService.findAll();
    }

    @GetMapping("/{id}")
    public MaterialResult findById(@PathVariable UUID id) {
        return materialService.findById(id);
    }

    @PostMapping
    public ResponseEntity<MaterialResult> create(@Valid @RequestBody MaterialRequest request) {
        MaterialResult result = materialService.create(
                new CreateMaterialCommand(request.code(), request.name()));
        return ResponseEntity
                .created(URI.create("/api/materials/" + result.id()))
                .body(result);
    }

    @PutMapping("/{id}")
    public MaterialResult update(@PathVariable UUID id, @Valid @RequestBody MaterialRequest request) {
        return materialService.update(new UpdateMaterialCommand(id, request.code(), request.name()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        materialService.delete(id);
    }
}
