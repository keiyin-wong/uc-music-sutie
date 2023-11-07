package com.unified.music.security.dao.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SecurityDAO {
	
	@Autowired
	private ContentManagerAccessAuditMapper contentManagerAccessAuditMapper;

	@Autowired
	private ContentManagerAccessMapper contentManagerAccessMapper;

	@Autowired
	private ContentProviderAccessAuditMapper contentProviderAccessAuditMapper;

	@Autowired
	private ContentProviderAccessMapper contentProviderAccessMapper;

	public ContentManagerAccessAuditMapper getContentManagerAccessAuditMapper() {
		return contentManagerAccessAuditMapper;
	}

	public void setContentManagerAccessAuditMapper(ContentManagerAccessAuditMapper contentManagerAccessAuditMapper) {
		this.contentManagerAccessAuditMapper = contentManagerAccessAuditMapper;
	}

	public ContentManagerAccessMapper getContentManagerAccessMapper() {
		return contentManagerAccessMapper;
	}

	public void setContentManagerAccessMapper(ContentManagerAccessMapper contentManagerAccessMapper) {
		this.contentManagerAccessMapper = contentManagerAccessMapper;
	}

	public ContentProviderAccessAuditMapper getContentProviderAccessAuditMapper() {
		return contentProviderAccessAuditMapper;
	}

	public void setContentProviderAccessAuditMapper(ContentProviderAccessAuditMapper contentProviderAccessAuditMapper) {
		this.contentProviderAccessAuditMapper = contentProviderAccessAuditMapper;
	}

	public ContentProviderAccessMapper getContentProviderAccessMapper() {
		return contentProviderAccessMapper;
	}

	public void setContentProviderAccessMapper(ContentProviderAccessMapper contentProviderAccessMapper) {
		this.contentProviderAccessMapper = contentProviderAccessMapper;
	}
}
