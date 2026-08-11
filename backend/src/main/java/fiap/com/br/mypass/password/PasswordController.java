package fiap.com.br.mypass.password;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PasswordController {

    private final PasswordRepository repository;

    public PasswordController(PasswordRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/pass")
    public List<Password> getPasswords() {
        return repository.findAll();
    }
}
