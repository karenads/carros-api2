package br.com.senac.api_carros.repositorios;

import br.com.senac.api_carros.entidades.Carros;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarrosRepositorio extends JpaRepository<Carros, Long> {
}
