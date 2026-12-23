# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe como parámetro `LocalDateTime ahora` en el método `cancelar`, sin llamar nunca a `LocalDateTime.now()`.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09):
  - CA-07 (Cancelación tardía): `IllegalStateException`
  - CA-08 (Reserva de otra persona): `IllegalStateException`
  - CA-09 (Reserva inexistente): `IllegalArgumentException`

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`
