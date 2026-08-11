package fiap.com.br.mypass.auth;

public record Token(
        String token,
        String type,
        String username
) {
}
