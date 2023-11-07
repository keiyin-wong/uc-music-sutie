package com.unified.music.entities.contentmanageraccess;

import com.unified.music.entities.AccessAudit;
import com.unified.music.entities.Identifiable;
import lombok.ToString;

import java.util.List;

@ToString
public class ContentManagerAccess implements Identifiable {

    private Long id;
    private String username;
    private List<AccessAudit> accessAuditList;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setAccessAuditList(List<AccessAudit> accessAuditList) {
        this.accessAuditList = accessAuditList;
    }

    @Override
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public List<AccessAudit> getAccessAuditList() {
        return accessAuditList;
    }
}
