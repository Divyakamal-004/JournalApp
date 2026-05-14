package com.kamal.journalApp.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

//name is given to collection to map
@Document(collection = "journal_entries")  //this will be treated as row in the database after making it document
@Data
public class JournalEntry {

    @Id
    private ObjectId id;

    private String title;

    private String content;
    private LocalDateTime date;


}
