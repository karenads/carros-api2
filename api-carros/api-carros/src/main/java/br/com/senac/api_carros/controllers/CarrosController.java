package br.com.senac.api_carros.controllers;

import br.com.senac.api_carros.dtos.CarrosRequestDto;
import br.com.senac.api_carros.entidades.Carros;
import br.com.senac.api_carros.services.CarrosService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping
public class CarrosController {
    private CarrosService carroServices;

    public CarrosController(CarrosService clientesServices) {
        this.carroServices = clientesServices;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Carros>> listar() {
        return ResponseEntity.ok(carroServices.listar());
    }

    @PostMapping("/criar")
    public ResponseEntity<Carros> criar(
            @RequestBody CarrosRequestDto carro) {
        try {
            return ResponseEntity.ok(carroServices.criar(carro));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Carros> atualizar(
            @RequestBody CarrosRequestDto carro,
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(carroServices.atualizar(id, carro));
        } catch (RuntimeException e) {
            return ResponseEntity.
                    badRequest().
                    body(null);
        } catch (Exception e) {
            return ResponseEntity.
                    internalServerError().
                    body(null);
        }
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {
        try {
            carroServices.deletar(id);
            return ResponseEntity.ok(null);
        } catch (RuntimeException e) {
            return ResponseEntity.
                    badRequest().
                    body(null);
        } catch (Exception e) {
            return ResponseEntity.
                    internalServerError().
                    body(null);
        }
    }
}