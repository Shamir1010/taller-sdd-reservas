# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el espacio cuando ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva vigente, cuando la cancela con la anticipación mínima permitida, entonces la reserva queda cancelada. [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?] [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva vigente, cuando intenta cancelarla fuera del tiempo mínimo de anticipación, entonces el sistema rechaza la cancelación con el mensaje correspondiente. [NECESITA ACLARACIÓN: ¿qué mensaje exacto se muestra?]
- **CA-08 · Reserva de otra persona.** Dado una reserva que pertenece a un estudiante, cuando otro estudiante intenta cancelarla, entonces el sistema aplica la regla definida por el cliente. [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe en el sistema, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje correspondiente. [NECESITA ACLARACIÓN: ¿qué mensaje exacto se muestra?]

## Fuera de alcance

- Modificar o reprogramar el horario de una reserva existente.
- Cancelaciones realizadas por docentes o administradores.
