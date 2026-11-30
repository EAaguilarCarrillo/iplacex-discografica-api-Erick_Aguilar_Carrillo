package cl.iplacex.discografia.artistas;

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
public class ArtistaController {

    @Autowired
    private IArtistaRepository artistaRepositorio;

    @PostMapping(value = "/artista", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleInsertArtistaRequest(@RequestBody Artista artistaNuevo) {
        Artista artistaGuardado = artistaRepositorio.insert(artistaNuevo);
        return new ResponseEntity<>(artistaGuardado, HttpStatus.CREATED);
    }

    @GetMapping(value = "/artistas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Artista>> HandleGetAristasRequest() {
        List<Artista> listaArtistas = artistaRepositorio.findAll();
        return new ResponseEntity<>(listaArtistas, HttpStatus.OK);
    }

    @GetMapping(value = "/artista/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleGetArtistaRequest(@PathVariable("id") String identificador) {
        Optional<Artista> artistaEncontrado = artistaRepositorio.findById(identificador);
        if (artistaEncontrado.isPresent()) {
            return new ResponseEntity<>(artistaEncontrado.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Artista no encontrado", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/artista/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleUpdateArtistaRequest(@PathVariable("id") String identificador, @RequestBody Artista artistaActualizar) {
        if (artistaRepositorio.existsById(identificador)) {
            artistaActualizar._id = identificador;
            Artista artistaGuardado = artistaRepositorio.save(artistaActualizar);
            return new ResponseEntity<>(artistaGuardado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Artista no encontrado", HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/artista/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleDeleteArtistaRequest(@PathVariable("id") String identificador) {
        if (artistaRepositorio.existsById(identificador)) {
            artistaRepositorio.deleteById(identificador);
            return new ResponseEntity<>("Artista eliminado", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Artista no encontrado", HttpStatus.NOT_FOUND);
        }
    }
}