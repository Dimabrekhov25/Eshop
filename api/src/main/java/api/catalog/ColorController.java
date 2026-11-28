package api.catalog;

import api.catalog.dto.ColorRequest;
import jakarta.validation.Valid;
import org.application.catalog.command.color.CreateColorCommand;
import org.application.catalog.command.color.UpdateColorCommand;
import org.application.catalog.dto.color.ColorResult;
import org.application.catalog.service.ColorService;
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
@RequestMapping("/api/colors")
public class ColorController {

    private final ColorService colorService;

    public ColorController(ColorService colorService) {
        this.colorService = colorService;
    }

    @GetMapping
    public List<ColorResult> findAll() {
        return colorService.findAll();
    }

    @GetMapping("/{id}")
    public ColorResult findById(@PathVariable UUID id) {
        return colorService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ColorResult> create(@Valid @RequestBody ColorRequest request) {
        ColorResult result = colorService.create(
                new CreateColorCommand(request.name(), request.hexCode()));
        return ResponseEntity
                .created(URI.create("/api/colors/" + result.id()))
                .body(result);
    }

    @PutMapping("/{id}")
    public ColorResult update(
            @PathVariable UUID id,
            @Valid @RequestBody ColorRequest request) {
        return colorService.update(new UpdateColorCommand(id, request.name(), request.hexCode()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        colorService.delete(id);
    }
}
