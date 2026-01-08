@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @Test
    void deveCriarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Lucas");
        usuario.setEmail("lucas@email.com");

        when(repository.save(any())).thenReturn(usuario);

        UsuarioResponseDTO response = service.criar(
            new UsuarioRequestDTO("Lucas", "lucas@email.com")
        );

        assertEquals("Lucas", response.nome());
    }
}
