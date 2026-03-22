package com.cinesmart.backend.model;

public class IndianMovieData {

    private String imdbId;
    private String story;
    private String summary;
    private String tagline;

    public IndianMovieData(String imdbId, String story, String summary, String tagline) {
        this.imdbId = imdbId;
        this.story = story;
        this.summary = summary;
        this.tagline = tagline;
    }

    public String getImdbId() { return imdbId; }
    public String getStory() { return story; }
    public String getSummary() { return summary; }
    public String getTagline() { return tagline; }

    // For AI similarity
    public String getCombinedText() {
        return story + " " + summary + " " + tagline;
    }
}