@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioResponseDTO criar(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());

        Usuario salvo = repository.save(usuario);

        return new UsuarioResponseDTO(
            salvo.getId(),
            salvo.getNome(),
            salvo.getEmail()
        );
    }
}
