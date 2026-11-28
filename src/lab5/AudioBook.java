package lab5;

public class AudioBook implements Book{
	private String title;
    private boolean isAvailable;
    private String narrator;     // unique property
    private int durationInMinutes; // unique property

    
    public AudioBook(String title) {
        this(title, "Unknown Narrator", 0);
    }

    
	public AudioBook(String title, String narrator, int durationMinutes) {
        this.title = title;
        this.narrator = narrator;
        this.durationInMinutes = durationMinutes;
        this.isAvailable = true;
    }
	
	@Override 
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	@Override
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	@Override
	public boolean getIsAvailable() {
		return isAvailable;
	}
	// methods unique to AudioBook
    public String getNarrator() {
        return narrator;
    }

    public void setNarrator(String narrator) {
        this.narrator = narrator;
    }

    public int getDurationMinutes() {
        return durationInMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationInMinutes = durationMinutes;
    }
    @Override
    public String toString() {
        return "AudioBook: " + title + " [narrated by " + narrator 
               + ", " + durationInMinutes + " min]";
    }

}