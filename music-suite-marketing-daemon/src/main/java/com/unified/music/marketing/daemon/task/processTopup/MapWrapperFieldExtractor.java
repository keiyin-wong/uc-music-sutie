package com.unified.music.marketing.daemon.task.processTopup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.batch.item.file.transform.FieldExtractor;
import org.springframework.util.Assert;

/**
 * Reference: org.springframework.batch.item.file.transform.BeanWrapperFieldExtractor
 * 
 * @author tt_oon
 *
 */
public class MapWrapperFieldExtractor implements FieldExtractor<Map>{
	
	private String[] names;

	/**
	 * @param names field names to be extracted by the {@link #extract(Object)} method.
	 */
	public void setNames(String[] names) {
		Assert.notNull(names, "Names must be non-null");
		this.names = Arrays.asList(names).toArray(new String[names.length]);
	}

	@Override
	public Object[] extract(Map item) {
		// TODO Auto-generated method stub
		
		List<Object> values = new ArrayList<>();

		for (String propertyName : this.names) {
			values.add(item.get(propertyName));
		}
		return values.toArray();		
	}


}
