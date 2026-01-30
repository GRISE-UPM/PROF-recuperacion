package com.recuperacion;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class SegmentoTest {
    
    @Test
    public void calculoLongitudTest() {
        Punto inicio = mock(Punto.class);
        Punto fin = mock(Punto.class);
        
        when(inicio.getX()).thenReturn(0.0);
        when(inicio.getY()).thenReturn(0.0);
        when(fin.getX()).thenReturn(1.0);
        when(fin.getY()).thenReturn(1.0);
        
        Segmento seg = new Segmento(inicio, fin);
        
        assertEquals(1.414, seg.longitud(), 0.001);
        
        verify(inicio).getX();
        verify(inicio).getY();
        verify(fin).getX();
        verify(fin).getY();
    }

    @Test
    public void interaccionLongitudTest() {
        Punto inicio = mock(Punto.class);
        Punto fin = mock(Punto.class);
        
        when(inicio.getX()).thenReturn(0.0);
        when(inicio.getY()).thenReturn(0.0);
        when(fin.getX()).thenReturn(1.0);
        when(fin.getY()).thenReturn(1.0);
        
        Segmento seg = new Segmento(inicio, fin);
        seg.longitud();
        
        verify(inicio).getX();
        verify(inicio).getY();
        verify(fin).getX();
        verify(fin).getY();
    }
}
