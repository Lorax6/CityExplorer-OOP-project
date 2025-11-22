package ui;

public enum ButtonNames {
    ADDLOCATION("Add location"),
    LOCATIONS("Show all locations"),
    REMOVELOCATION("Remove location"),
    SETRATING("set rating"), //TBD
    LOCATIONTYPE("Location type"),
    STATS("Get stats"),
    NEXTSTOP("Your next stop!");
    
    private final String name;

    //EFFECTS: constructs a buttonName with given name
    ButtonNames(String name) {
        this.name = name;
    }

    public String getValue() {
        return name;
    }

}
