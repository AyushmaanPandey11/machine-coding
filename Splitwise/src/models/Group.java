package models;

import java.util.List;

public class Group {
    private String id;
    private List<String> users;
    private String title;
    private String imageUrl;

    public Group(String id, List<String> users, String title, String imageUrl) {
        this.id = id;
        this.users = users;
        this.title = title;
        this.imageUrl = imageUrl;
    }

    public List<String> getUsers() {
        return users;
    }

    public String getId(){
        return id;
    }
}
