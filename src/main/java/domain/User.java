/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.ZonedDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    @JsonProperty("login")
    private String username;
    private String name;
    @JsonProperty("avatar_url")
    private String avatarUrl;
    private String bio;
    private Integer followers;
    private Integer following;
    private String location;
    private String blog;
    @JsonProperty("created_at")
    private ZonedDateTime createdAt;

    private String message;
    public User() {}

    @Override
    public String toString() {
        return "Perfil de " + username +
               "\nNombre: " + (name != null ? name : "N/A") +
               "\nBio: " + (bio != null ? bio : "N/A") +
               "\nSeguidores: " + followers +
               ", Seguidos: " + following +
               "\nUbicación: " + (location != null ? location : "N/A") +
               "\nBlog: " + (blog != null ? blog : "N/A") +
               "\nCreado en: " + (createdAt != null ? createdAt.toLocalDate() : "N/A") +
               "\nAvatar URL: " + (avatarUrl != null ? avatarUrl : "N/A");
    }
    public String getLogin() {
        return username;
    }
    public String getName() {
        return name;
    }
    public String getBio() {
        return bio;
    }
    public Integer getFollowersCount() {
        return followers;
    }
    public Integer getFollowingCount() {
        return following;
    }
    public String getLocation() {
        return location;
    }
    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }
    public String getAvatarUrl() {
        return avatarUrl;
    }
    
    public String getBlog() {
        return blog;
    }
    public String getMessage() {
        return message;
    }
    public boolean isValid() {
        return username != null;
    }
}