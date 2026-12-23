# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el espacio cuando ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva vigente, cuando la cancela con al menos 1 hora de anticipación antes del inicio (exactamente 1 hora antes sí se puede), entonces la reserva queda cancelada, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite de reservas del estudiante.
- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva vigente, cuando intenta cancelarla con menos de 1 hora de anticipación antes del inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva que pertenece a un estudiante, cuando otro estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe en el sistema, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar o reprogramar el horario de una reserva existente.
- Cancelaciones realizadas por docentes o administradores.
