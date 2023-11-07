package com.unified.music.entities.contentprovideraccess;

import com.unified.music.entities.AccessAudit;
import com.unified.music.entities.Identifiable;
import lombok.ToString;

import java.util.List;

@ToString
public class ContentProviderAccess implements Identifiable {

    private Long id;
    private String username;
    private Long contentProviderId;
    private List<AccessAudit> accessAuditList;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setContentProviderId(Long contentProviderId) {
        this.contentProviderId = contentProviderId;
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

    public Long getContentProviderId() {
        return contentProviderId;
    }

    public List<AccessAudit> getAccessAuditList() {
        return accessAuditList;
    }
}
