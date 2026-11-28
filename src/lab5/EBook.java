package lab5;

public class EBook implements Book{
	private String title;
	private boolean isAvailable;
	private String fileFormat;
	private double fileSizeMB;
	
	public EBook(String title) {
        this(title, "PDF", 1.0);
    }
	
	public EBook(String title, String fileFormat, double fileSizeMB) {
        this.title = title;
        this.fileFormat = fileFormat;
        this.fileSizeMB = fileSizeMB;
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
	// methods unique to EBook
    public String getFileFormat() {
        return fileFormat;
    }

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }

    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }
	@Override 
	public String toString() {
		return "EBook: " + title + " [" + fileFormat + ", " + fileSizeMB + " MB]";
	}

}
