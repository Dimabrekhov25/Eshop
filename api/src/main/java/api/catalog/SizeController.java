package api.catalog;

import api.catalog.dto.SizeRequest;
import jakarta.validation.Valid;
import org.application.catalog.command.size.CreateSizeCommand;
import org.application.catalog.command.size.UpdateSizeCommand;
import org.application.catalog.dto.size.SizeResult;
import org.application.catalog.service.SizeService;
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
@RequestMapping("/api/sizes")
public class SizeController {

    private final SizeService sizeService;

    public SizeController(SizeService sizeService) {
        this.sizeService = sizeService;
    }

    @GetMapping
    public List<SizeResult> findAll() {
        return sizeService.findAll();
    }

    @GetMapping("/{id}")
    public SizeResult findById(@PathVariable UUID id) {
        return sizeService.findById(id);
    }

    @PostMapping
    public ResponseEntity<SizeResult> create(@Valid @RequestBody SizeRequest request) {
        SizeResult result = sizeService.create(
                new CreateSizeCommand(request.code(), request.name(), request.sortOrder()));
        return ResponseEntity
                .created(URI.create("/api/sizes/" + result.id()))
                .body(result);
    }

    @PutMapping("/{id}")
    public SizeResult update(@PathVariable UUID id, @Valid @RequestBody SizeRequest request) {
        return sizeService.update(
                new UpdateSizeCommand(id, request.code(), request.name(), request.sortOrder()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        sizeService.delete(id);
    }
}
