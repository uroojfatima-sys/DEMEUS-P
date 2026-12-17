package com.demeus.model;

public abstract class Artifact {
    private String id, title, origin, era, description;
    private int year;
    private ArtifactCategory category;
    private Condition condition;
    protected Artifact(String id, String title, ArtifactCategory category, String origin, String era, int year, String description, Condition condition) {
        this.id=id; this.title=title; this.category=category; this.origin=origin; this.era=era; this.year=year; this.description=description; this.condition=condition;
    }
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public ArtifactCategory getCategory(){return category;} public void setCategory(ArtifactCategory v){category=v;}
    public String getOrigin(){return origin;} public void setOrigin(String v){origin=v;}
    public String getEra(){return era;} public void setEra(String v){era=v;}
    public int getYear(){return year;} public void setYear(int v){year=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public Condition getCondition(){return condition;} public void setCondition(Condition v){condition=v;}
}
