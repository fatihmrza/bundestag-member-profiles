package db.bundestag.digital.data;

import java.time.LocalDate;


/**
 * interface Rede for defining speech methods.
 */
public interface Rede {

    String getContent();

    int getSpeakerId();

    LocalDate getDate();

    String getAgendaItem();

    int getLegislativePeriod();

    String getContentId();

}
