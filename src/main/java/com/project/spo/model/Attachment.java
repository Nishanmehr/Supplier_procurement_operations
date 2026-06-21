package com.project.spo.model;


import com.project.spo.enums.AttachmentType;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "attachments")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Attachment extends GlobalRecord {
    private String attachmentId;
    private String attachmentUrl;
    @Enumerated
    private AttachmentType attachmentType;
    private String attachmentDescription;
    private String fileOriginalName;
    private String fileSystemName;
}
