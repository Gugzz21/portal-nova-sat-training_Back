@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criar(
        @RequestBody UsuarioRequestDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.criar(dto));
    }
}
