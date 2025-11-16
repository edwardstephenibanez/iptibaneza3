package com.example.myappibanez;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

public class Episodes {

    private String title;
    private String description;

    // Holds the resource ID of the image (e.g., R.drawable.my_episode_image)
    @DrawableRes
    private int imageResId;

    // Field to hold the resource ID of the subtitle string
    @StringRes
    private int subtitleResId;

    // Required public no-argument constructor for Firebase deserialization
    public Episodes() {
    }

    // Constructor (Updated to include subtitleResId)
    public Episodes(String title, String description, @DrawableRes int imageResId, @StringRes int subtitleResId) {
        this.title = title;
        this.description = description;
        this.imageResId = imageResId;
        this.subtitleResId = subtitleResId; // Initialize the subtitle ID in the constructor
    }

    // --- Getters and Setters ---

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retrieves the resource ID for the image associated with this episode.
     *
     * @return The Android Drawable Resource ID (e.g., R.drawable.episode_1)
     */
    @DrawableRes
    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(@DrawableRes int imageResId) {
        this.imageResId = imageResId;
    }

    /**
     * Retrieves the resource ID for the subtitle string.
     *
     * @return The Android String Resource ID (e.string., R.string.episode_subtitle)
     */
    @StringRes // Added annotation for clarity
    public int getSubtitleResId() { // Renamed method for consistency
        // FIX: Return the class field, not a new local variable
        return subtitleResId;
    }

    public void setSubtitleResId(@StringRes int subtitleResId) { // Renamed method for consistency
        this.subtitleResId = subtitleResId;
    }
}