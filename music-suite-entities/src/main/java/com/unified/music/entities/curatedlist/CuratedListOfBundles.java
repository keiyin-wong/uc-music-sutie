package com.unified.music.entities.curatedlist;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import com.unified.music.entities.Approvable;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleList;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class CuratedListOfBundles implements Approvable {
	
	private long id;
	private String name;
	private String description;
	private Boolean show = true;
	private int approvalStatusValue;
    private ApprovalStatus approvalStatus = ApprovalStatus.APPROVED;
	private int version;
	private String createdBy;
	private String lastModifiedBy;
	private String approvedBy;
	private int listType;
	private String remark1;
	private String remark2;
	private String remark3;
	private String remark4;
	private String remark5;
	private Date approvedDate;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	private List<BundleList> bundleListList;
	
	@Override
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
        this.approvalStatusValue = approvalStatus.getValue();
    }
	
    @Override
    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }
    
    @Override
    public String getApprovalStatusDescription(){
        return approvalStatus.getDescription();
    }

	public void setApprovalStatusValue(int approvalStatusValue) {
		this.approvalStatusValue = approvalStatusValue;
		
		this.approvalStatus = ApprovalStatus.getEnumByValue(approvalStatusValue);
	}
	
	public long getId() {
		return id;
	}
	
	public void setId(long id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public Boolean getShow() {
		return show;
	}
	
	public void setShow(Boolean show) {
		this.show = show;
	}
	
	public int getApprovalStatusValue() {
		return approvalStatusValue;
	}
	
	public int getVersion() {
		return version;
	}
	
	public void setVersion(int version) {
		this.version = version;
	}
	
	public String getCreatedBy() {
		return createdBy;
	}
	
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
	public String getLastModifiedBy() {
		return lastModifiedBy;
	}
	
	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}
	
	public String getApprovedBy() {
		return approvedBy;
	}
	
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	
	public int getListType() {
		return listType;
	}
	
	public void setListType(int listType) {
		this.listType = listType;
	}

	public String getRemark1() {
		return remark1;
	}
	
	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}
	
	public String getRemark2() {
		return remark2;
	}
	
	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}
	
	public String getRemark3() {
		return remark3;
	}
	
	public void setRemark3(String remark3) {
		this.remark3 = remark3;
	}
	
	public String getRemark4() {
		return remark4;
	}
	
	public void setRemark4(String remark4) {
		this.remark4 = remark4;
	}
	
	public String getRemark5() {
		return remark5;
	}
	
	public void setRemark5(String remark5) {
		this.remark5 = remark5;
	}
	
	public Date getApprovedDate() {
		return approvedDate;
	}
	
	public void setApprovedDate(Date approvedDate) {
		this.approvedDate = approvedDate;
	}
	
	public Date getRecordCreateDate() {
		return recordCreateDate;
	}
	
	public void setRecordCreateDate(Date recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}
	
	public Date getRecordLastUpdate() {
		return recordLastUpdate;
	}
	
	public void setRecordLastUpdate(Date recordLastUpdate) {
		this.recordLastUpdate = recordLastUpdate;
	}

	public List<BundleList> getBundleListList() {
		return bundleListList;
	}

	public void setBundleListList(List<BundleList> bundleListList) {
		this.bundleListList = bundleListList;
	}
	
	public void setBundleList(List<Bundle> bundleList) {
		if (bundleList == null) {
			this.bundleListList = null;
		} else {
			this.bundleListList = bundleList.stream().map((Bundle b) -> {
				BundleList clonedBundleList = new BundleList();
				clonedBundleList.setBundle(b);
				return clonedBundleList;
			}).collect(Collectors.toList());
		}
	}
	
	@ApiModelProperty(required = true)
	public List<Bundle> getBundleList() {
		if (this.bundleListList == null) {
			return Collections.emptyList();
		} else {
			return bundleListList.stream().map(BundleList::getBundle).filter(Objects::nonNull).collect(Collectors.toList());
		}
	}
}
