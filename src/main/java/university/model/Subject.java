package university.model;

public class Subject {

    private String code;
    private String name;
    private String midterm;   // "0 / 0" format
    private String participation;
    private String report;
    private int absences;
    private String notes;

    public Subject(String code, String name, String midterm,
                   String participation, String report, int absences, String notes) {
        this.code = code;
        this.name = name;
        this.midterm = midterm;
        this.participation = participation;
        this.report = report;
        this.absences = absences;
        this.notes = notes;
    }

    public String getCode()          { return code; }
    public String getName()          { return name; }
    public String getMidterm()       { return midterm; }
    public String getParticipation() { return participation; }
    public String getReport()        { return report; }
    public int getAbsences()         { return absences; }
    public String getNotes()         { return notes; }
}
