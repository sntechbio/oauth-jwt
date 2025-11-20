package br.com.oauthjwt.config;

import br.com.oauthjwt.entity.Role;
import br.com.oauthjwt.entity.User;
import br.com.oauthjwt.repository.RoleRepository;
import br.com.oauthjwt.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadData(UserRepository userRepo,
                               RoleRepository roleRepo,
                               PasswordEncoder encoder) {
        return args -> {

            Role rListarAdm = roleRepo.findByNome("ADM_LISTAR")
                    .orElseGet(() -> roleRepo.save(new Role(null, "ADM_LISTAR")));

            Role rCriarAdm = roleRepo.findByNome("ADM_CRIAR")
                    .orElseGet(() -> roleRepo.save(new Role(null, "ADM_CRIAR")));

            Role rEditarAdm = roleRepo.findByNome("ADM_EDITAR")
                    .orElseGet(() -> roleRepo.save(new Role(null, "ADM_EDITAR")));

            Role rDeletarAdm = roleRepo.findByNome("ADM_DELETAR")
                    .orElseGet(() -> roleRepo.save(new Role(null, "ADM_DELETAR")));

            Role rListarCliente = roleRepo.findByNome("CLIENTE_LISTAR")
                    .orElseGet(() -> roleRepo.save(new Role(null, "CLIENTE_LISTAR")));


            if (userRepo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("123456"));
                admin.setRoles(Set.of(
                        rListarAdm, rCriarAdm, rEditarAdm, rDeletarAdm, rListarCliente
                ));
                userRepo.save(admin);
            }

            if (userRepo.findByUsername("cliente").isEmpty()) {
                User cliente = new User();
                cliente.setUsername("cliente");
                cliente.setPassword(encoder.encode("123456"));
                cliente.setRoles(Set.of(rListarCliente));
                userRepo.save(cliente);
            }
        };
    }

}
