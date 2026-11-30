package cl.iplacex.discografia.discos;

import cl.iplacex.discografia.artistas.IArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DiscoController {

    @Autowired
    private IDiscoRepository discoRepositorio;

    @Autowired
    private IArtistaRepository artistaRepositorio;

    @PostMapping(value = "/disco", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandlePostDiscoRequest(@RequestBody Disco discoNuevo) {
        if (artistaRepositorio.existsById(discoNuevo.idArtista)) {
            Disco discoGuardado = discoRepositorio.insert(discoNuevo);
            return new ResponseEntity<>(discoGuardado, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("El artista asociado no existe", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/discos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> HandleGetDiscosRequest() {
        List<Disco> listaDiscos = discoRepositorio.findAll();
        return new ResponseEntity<>(listaDiscos, HttpStatus.OK);
    }

    @GetMapping(value = "/disco/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleGetDiscoRequest(@PathVariable("id") String identificador) {
        Optional<Disco> discoEncontrado = discoRepositorio.findById(identificador);
        if (discoEncontrado.isPresent()) {
            return new ResponseEntity<>(discoEncontrado.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Disco no encontrado", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/artista/{id}/discos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> HandleGetDiscosByArtistaRequest(@PathVariable("id") String identificadorArtista) {
        List<Disco> listaDiscos = discoRepositorio.findDiscosByIdArtista(identificadorArtista);
        return new ResponseEntity<>(listaDiscos, HttpStatus.OK);
    }
}