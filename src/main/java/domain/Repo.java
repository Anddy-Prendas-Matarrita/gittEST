
package domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.ZonedDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Repo {

    private String name;
    private String description;
    private String language;
    @JsonProperty("stargazers_count")
    private Integer stargazersCount; 
    @JsonProperty("forks_count")
    private Integer forksCount;
    @JsonProperty("updated_at")
    private ZonedDateTime updatedAt; 

    public Repo() {}


    @Override
    public String toString() {
        return "  - " + name +
               " (Lenguaje: " + (language != null ? language : "N/A") + ")" +
               "\n    Descripción: " + (description != null ? (description.length() > 50 ? description.substring(0, 50) + "..." : description) : "Sin descripción") +
               "\n    Estrellas: " + stargazersCount +
               ", Forks: " + forksCount +
               ", Última actualiz.: " + (updatedAt != null ? updatedAt.toLocalDate() : "N/A");
    }
    
    public String getName() {
        return name;
    }
    public String getLanguage() {
        return language;
    }
    public Integer getStargazersCount() {
        return stargazersCount;
    }
    public ZonedDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public String getDescription() {
        return description;
    }
    public Integer getForksCount() {
        return forksCount;
    }
}