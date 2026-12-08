package ${package};

import ${package}.controller.${entidad}Controller;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Comprueba que el contexto de Spring arranca con JPA, seguridad y controladores.
 */
@SpringBootTest
@ActiveProfiles("test")
class ${nombreClase}ApplicationTests {

    @Test
    @DisplayName("El contexto de la aplicacion se levanta sin errores")
    void elContextoSeLevanta(@Autowired ApplicationContext contexto) {
        assertThat(contexto.getBean(${entidad}Controller.class)).isNotNull();
    }
}
