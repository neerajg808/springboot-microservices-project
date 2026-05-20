package com.neeru.TodoApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDto {

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getShortDesc() {
        return shortDesc;
    }

    public String getCategory() {
        return category;
    }

    private int id;
    private String title;
    private String shortDesc;
    //update only:
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private  String category;

    public void setId(int l) {
        this.id=l;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setShotDesc(String Desc){
        this.shortDesc=Desc;
    }
    public void setCategory(String category){
        this.category=category;
    }

}
