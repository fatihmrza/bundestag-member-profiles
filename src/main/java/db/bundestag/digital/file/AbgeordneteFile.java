package db.bundestag.digital.file;

import db.bundestag.digital.data.Abgeordnete;
import db.bundestag.digital.data.Rede;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * AbgeordneteFile class for defining deputy instances, which will be loaded from a file and implements Abgeordntete.
 * @author Fatih Mirza
 */
public class AbgeordneteFile implements Abgeordnete {

    private final int id;
    private final String firstName;
    private final String lastName;
    private final String party;
    private final ArrayList<Integer> legislativePeriods;
    private final String profession;
    private final LocalDate birthdate;
    private final String birthplace;
    private final String gender;
    private final LocalDate deathdate;
    private final String academicTitle;
    private final String salutionTitle;
    private final List<Rede> speeches;


    /**
     * Creates a deputy from data read from a file.
     * @param id deputy ID
     * @param firstName first name
     * @param lastName last name
     * @param party party name
     * @param legislativePeriods legislative periods
     * @param profession profession
     * @param birthdate date of birth
     * @param birthplace place of birth
     * @param gender gender
     * @param deathdate date of death
     * @param academicTitle academic title
     * @param salutionTitle salutation title
     * @param speeches speeches of the deputy
     */

    private AbgeordneteFile(int id, String firstName, String lastName, String party, ArrayList<Integer> legislativePeriods, String profession, LocalDate birthdate, String birthplace, String gender, LocalDate deathdate, String academicTitle, String salutionTitle, List<Rede> speeches){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.party = party;
        this.legislativePeriods = legislativePeriods;
        this.profession = profession;
        this.birthdate = birthdate;
        this.birthplace = birthplace;
        this.gender = gender;
        this.deathdate = deathdate;
        this.academicTitle = academicTitle;
        this.salutionTitle = salutionTitle;
        this.speeches = speeches;
    }

    /**
     * getter method for id.
     * @return id
     */
    @Override
    public int getId(){
        return this.id;
        }

    /**
     * getter method for firstname.
     * @return firstname
     */
    @Override
    public String getFirstName(){
        return this.firstName;
    }

    /**
     * getter method for lastname.
     * @return lastname
     */
    @Override
    public String getLastName(){
        return this.lastName;
    }

    /**
     * getter method for party.
     * @return party
     */
    @Override
    public String getParty(){
        return this.party;
    }

    /**
     * getter method for legislativePeriods.
     * @return list of all legislative periods.
     */
    @Override
    public ArrayList<Integer> getLegislativePeriods(){
        return this.legislativePeriods;
    }

    /**
     * getter method for profession.
     * @return profession
     */
    @Override
    public String getProfession(){
        return this.profession;
    }

    /**
     * getter method for birthdate
     * @return birthdate
     */
    @Override
    public LocalDate getBirthdate(){
        return this.birthdate;
    }

    /**
     * getter method for birthplace.
     * @return birthplace
     */
    @Override
    public String getBirthplace(){
        return this.birthplace;
    }

    /**
     * getter method for gender.
     * @return gender
     */
    @Override
    public String getGender(){
        return this.gender;
    }

    /**
     * getter method for deathdate.
     * @return deathdate
     */
    @Override
    public LocalDate getDeathdate(){
        return this.deathdate;
    }

    /**
     * getter method for academic title.
     * @return academic title
     */
    @Override
    public String getAcademicTitle(){
        return this.academicTitle;
    }

    /**
     * getter method for salution title.
     * @return salution title
     */
    @Override
    public String getSalutionTitle() {
        return salutionTitle;
    }

    /**
     * getter method for all speeches.
     * @return list of all speeches.
     */
    public List<Rede> getSpeeches() {
        return speeches;
    }

    /**
     * overriding toString() method for printing a deputy with his all attributes.
     * @return String
     */
    @Override
    public String toString(){
        return ("id: " + this.id + " " + "name: " + this.firstName + " " + this.lastName + "party: "+ this.party + " " + "legislative periods: " + this.legislativePeriods.toString() + " " +
                "profession: " + this.profession + " " + "birthdate: " + this.birthdate + " " + "birthplace: " + this.birthplace + " " + "gender: " + this.gender + " " + "deathdate: " + this.deathdate + " " + "academic title: " + this.academicTitle + " " + "salution title: " + this.salutionTitle);
    }

    /**
     * Creates a deputy from the given details and speeches.
     * @param id deputy ID
     * @param firstName first name
     * @param lastName last name
     * @param party party name
     * @param legislativePeriods legislative periods
     * @param profession profession
     * @param birthdate date of birth
     * @param birthplace place of birth
     * @param gender gender
     * @param deathdate date of death
     * @param academicTitle academic title
     * @param salutionTitle salutation title
     * @param speeches speeches of the deputy
     * @return the new deputy
     */
    protected static AbgeordneteFile createAbgeordneteFile(int id, String firstName, String lastName, String party, ArrayList<Integer> legislativePeriods, String profession,
                                                           LocalDate birthdate, String birthplace, String gender, LocalDate deathdate, String academicTitle, String salutionTitle, List<Rede> speeches){
        return new AbgeordneteFile(id,firstName, lastName, party, legislativePeriods, profession,birthdate, birthplace, gender,deathdate, academicTitle, salutionTitle, speeches);
    }
}