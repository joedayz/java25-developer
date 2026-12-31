package pe.joedayz.huecos;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.zone.ZoneOffsetTransition;

/**
 * Daylight saving time con Date-Time API: isDaylightSavings, gap (hora que no existe)
 * y overlap (hora que existe dos veces).
 */
public class DstMain {

    static void main() {
        ZoneId london = ZoneId.of("Europe/London");

        ZonedDateTime invierno = ZonedDateTime.of(2026, 1, 15, 12, 0, 0, 0, london);
        ZonedDateTime verano = ZonedDateTime.of(2026, 7, 15, 12, 0, 0, 0, london);

        System.out.println("invierno " + invierno + " DST="
                + london.getRules().isDaylightSavings(invierno.toInstant())
                + " offset=" + invierno.getOffset());
        System.out.println("verano   " + verano + " DST="
                + london.getRules().isDaylightSavings(verano.toInstant())
                + " offset=" + verano.getOffset());

        ZoneOffsetTransition gap = london.getRules()
                .nextTransition(LocalDateTime.of(2026, 3, 1, 0, 0)
                        .atZone(london).toInstant());
        System.out.println("próximo cambio: " + gap);
        System.out.println("es un hueco (salta una hora)? " + gap.isGap());

        LocalDateTime horaQueNoExiste = LocalDateTime.of(2026, 3, 29, 1, 30);
        ZonedDateTime ajustada = ZonedDateTime.of(horaQueNoExiste, london);
        System.out.println("1:30 del 29-mar-2026 no existe en Londres; Java resuelve a "
                + ajustada);
    }
}
