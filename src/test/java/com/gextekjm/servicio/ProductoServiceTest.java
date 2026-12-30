package com.gextekjm.servicio;

import com.gextekjm.modelo.Producto;
import com.gextekjm.repositorio.ProductoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repositorio;

    @InjectMocks
    private ProductoService servicio;

    private Producto crearProducto() {
        Producto p = new Producto();
        p.setCodigo("P001");
        p.setNombre("Teclado mecanico");
        p.setCategoria("Perifericos");
        p.setCantidad(15);
        p.setPrecio(new BigDecimal("250000.00"));
        return p;
    }

    @Test
    @DisplayName("Listar devuelve los productos del repositorio")
    void listarDevuelveProductos() {
        when(repositorio.findAll(any(Sort.class)))
                .thenReturn(List.of(crearProducto()));

        List<Producto> resultado = servicio.listar("");

        assertEquals(1, resultado.size());
        assertEquals("P001", resultado.get(0).getCodigo());
        verify(repositorio).findAll(any(Sort.class));
    }

    @Test
    @DisplayName("Listar devuelve lista vacia cuando no hay productos")
    void listarVacio() {
        when(repositorio.findAll(any(Sort.class)))
                .thenReturn(List.of());

        assertTrue(servicio.listar("").isEmpty());
        verify(repositorio).findAll(any(Sort.class));
    }

    @Test
    @DisplayName("Listar permite buscar por texto")
    void listarConTexto() {
        when(repositorio.buscar("teclado"))
                .thenReturn(List.of(crearProducto()));

        List<Producto> resultado = servicio.listar("teclado");

        assertEquals(1, resultado.size());
        verify(repositorio).buscar("teclado");
    }

    @Test
    @DisplayName("Guardar persiste un producto valido")
    void guardarProductoValido() {
        Producto p = crearProducto();

        when(repositorio.findByCodigoIgnoreCase("P001"))
                .thenReturn(Optional.empty());
        when(repositorio.save(any(Producto.class))).thenReturn(p);

        Producto guardado = servicio.guardar(p);

        assertNotNull(guardado);
        assertEquals("Teclado mecanico", guardado.getNombre());
        verify(repositorio).save(p);
    }
}
