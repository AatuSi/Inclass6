package entity;

import jakarta.persistence.Entity;

@Entity
public class EBook extends Book {
    private String downloadUrl;

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }
}
