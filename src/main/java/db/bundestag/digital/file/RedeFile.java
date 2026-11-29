package db.bundestag.digital.file;
import db.bundestag.digital.data.Rede;

import java.time.LocalDate;


/**
 * RedeFile class for defining deputy instances, which will be loaded from a file and implements Rede.
 * @author Fatih Mirza
 */
public class RedeFile implements Rede {
    private final String content;
    private final int speakerId;
    private final LocalDate date;
    private final String agendaItem;
    private final int legislativePeriod;
    private final String contentId;

    /**
     * Creates a speech from data read from a file.
     * @param content speech text
     * @param speakerId speaker ID
     * @param date speech date
     * @param agendaItem agenda item
     * @param legislativePeriod legislative period
     * @param contentId speech ID
     */
    private RedeFile(String content, int speakerId, LocalDate date, String agendaItem, int legislativePeriod, String contentId){
        this.content = content;
        this.speakerId = speakerId;
        this.date = date;
        this.agendaItem = agendaItem;
        this.legislativePeriod = legislativePeriod;
        this.contentId = contentId;
    }

    /**
     * getter method for content.
     * @return content
     */
    @Override
    public String getContent(){
        return this.content;
    }

    /**
     * getter method for speaker id.
     * @return speaker id
     */
    @Override
    public int getSpeakerId(){
        return this.speakerId;
    }

    /**
     * getter method for Data.
     * @return date
     */
    @Override
    public LocalDate getDate(){
        return this.date;
    }

    /**
     * getter method for agenda item.
     * @return agenda item
     */
    @Override
    public String getAgendaItem(){
        return this.agendaItem;
    }

    /**
     * getter method for legislative period.
     * @return legislative period
     */
    @Override
    public int getLegislativePeriod(){
        return this.legislativePeriod;
    }

    /**
     * getter method for content id.
     * @return content id
     */
    @Override
    public String getContentId(){
        return this.contentId;
    }

    /**
     * overriding String method to printing RedeFile instance with his attributes.
     * @return String
     */
    @Override
    public String toString(){
        return ("content: " + this.content + " " +"speaker id: " + this.speakerId + " " + "date: " + this.date + " " + "agenda item: " + this.agendaItem + " " + "legislative period: " + this.legislativePeriod + " " + "contentId: " + this.contentId);
    }

    /**
     * Creates a speech with the given details.
     * @param content speech text
     * @param speakerId speaker ID
     * @param date speech date
     * @param agendaItem agenda item
     * @param legislativePeriod legislative period
     * @param contentId speech ID
     * @return the new speech
     */
    protected static RedeFile createRede(String content, int speakerId, LocalDate date, String agendaItem, int legislativePeriod, String contentId){
        return new RedeFile(content, speakerId, date, agendaItem, legislativePeriod, contentId);
    }
}
