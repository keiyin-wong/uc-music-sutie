package com.unified.music.batch.file.fieldsetmapper;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import com.unified.batch.exception.InvalidDataException;
import com.unified.batch.file.SourceFile;
import com.unified.music.batch.services.DummyApiService;

@Component
public class FileFieldSet implements FieldSetMapper, InitializingBean{

	private Marker fatal = MarkerFactory.getMarker("FATAL");
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	private Map<String, String> methodNameMap;
	private Map<String, Integer> beanFieldNameIndex;
	private Map<String, String>	methodParameterType = new HashMap<>();
	private Map<String, Class>	methodParameterTypeClass = new HashMap<>();
	private boolean setterMethodLoaded;
	private Object beanClass;

	private final String PARA_STRING = "String";
	private final String PARA_INTEGER = "Integer";
	private final String PARA_DOUBLE = "Double";
	private final String PARA_LONG = "Long";
	private final String BYTE_ORDER_MARK = "\uFEFF";
	
	private boolean strictFieldCheck = false;
	private List<String> ignoreFields;

	private SourceFile sourceFile;
	private String sourcePathField;
	
	@Autowired
	private DummyApiService apiService;
	
	private String sourceFullPathField;

	private boolean returnEmptyObject = true;
	private boolean throwErrors = true;

	/**
	 * Note: Currently Setter Function Only Available for String Value
	 */
	@Override
	public Object mapFieldSet(FieldSet fieldSet) {
		if(fieldSet == null) {
			return null;
		}

		try
		{
			if(strictFieldCheck)
			{
				if(fieldSet.getFieldCount() != beanFieldNameIndex.size())
				{
					throw new InvalidDataException("Total fields required : "+beanFieldNameIndex.size()+". Current row total field : "+fieldSet.getFieldCount());
				}
			}
			

			Object obj = beanClass.getClass().newInstance();

			if(!setterMethodLoaded)
			{
				if(log.isDebugEnabled())
				{
					log.debug("Loading Setter Method....");
				}
				loadSetterMethod(obj);
				setterMethodLoaded = true;
			}

			Iterator<String> it = beanFieldNameIndex.keySet().iterator();

			StringBuilder buff = new StringBuilder();
			while(it.hasNext())
			{
				String key = it.next();

				Object value = null;
				if(this.methodParameterType.get(key) != null)
				{
					if(this.methodParameterType.get(key).equals(PARA_INTEGER))
					{
						value = (this.beanFieldNameIndex.get(key) != null) ? fieldSet.readInt(this.beanFieldNameIndex.get(key)) : null;
						value = (value != null) ? value : 0;
					}
					else if(this.methodParameterType.get(key).equals(PARA_DOUBLE))
					{
						value = (this.beanFieldNameIndex.get(key) != null) ? fieldSet.readString(this.beanFieldNameIndex.get(key)) : null;
						value = Double.parseDouble((String)value);
						value = (value != null) ? value : 0;
					}
					else if(this.methodParameterType.get(key).equals(PARA_LONG))
					{
						value = (this.beanFieldNameIndex.get(key) != null) ? fieldSet.readLong(this.beanFieldNameIndex.get(key)) : null;
						value = (value != null) ? value : 0;
					}
					else
					{
						value = (this.beanFieldNameIndex.get(key) != null) ? fieldSet.readString(this.beanFieldNameIndex.get(key)) : null;
						value = (value != null) ? value.toString() : null;
					}
				}

				if(value != null && value.toString().startsWith(BYTE_ORDER_MARK)) 
				{
					value = removeByteOrderMark(value);
				}

				//Object value = (this.beanFieldNameIndex.get(key) != null) ? fieldSet.readString(this.beanFieldNameIndex.get(key)) : null;
				beanValueSetter(obj, key, value);

				buff.append("Name: " + key + " Value: " + value + " ");
			}

			if(sourcePathField != null && sourcePathField.trim().length() != 0)
			{
				try
				{
					beanValueSetter(obj, sourcePathField, sourceFile.getSourceFile());
					buff.append("Name: " + sourcePathField + " Value: " + sourceFile.getSourceFile() + " ");
				}
				catch(Exception e)
				{
					log.warn("source path cant be set due to invalid source field : " + sourcePathField);
				}
			}
			
			if(sourceFullPathField != null && sourceFullPathField.trim().length() != 0)
			{
				try
				{
					beanValueSetter(obj, sourceFullPathField, sourceFile.getSourceFileFullPath());
					buff.append("Name: " + sourceFullPathField + " Value: " + sourceFile.getSourceFileFullPath() + " ");
				}
				catch(Exception e)
				{
					log.warn("source full path cant be set due to invalid source field : " + sourceFullPathField);
				}
			}

			if(log.isDebugEnabled())
			{
				log.debug("Processing Item [" + buff.toString() + "]");
			}
			return obj;
		}
		catch(Exception e)
		{
			log.error(fatal, "Invalid Line Item :: " + fieldSet, e);
			apiService.createErrorOutputFile(e.getMessage(), "Invalid Line Item :: "+fieldSet);
			if(throwErrors)
			{
				throw new RuntimeException(e);
			}

			try
			{
				if(returnEmptyObject)
				{
					Object obj = beanClass.getClass().newInstance();
					if(sourcePathField != null && sourcePathField.trim().length() != 0)
					{
						beanValueSetter(obj, sourcePathField, sourceFile.getSourceFile());
					}
					return obj;
				}
				else
				{
					return null;
				}
			}
			catch(Exception ef)
			{
				log.error("No Such Bean Found", ef);
				throw new NoClassDefFoundError();
			}
		}
	}

	private void beanValueSetter(Object obj, String beanFieldName, Object value) throws Exception
	{
		Class beanClass = obj.getClass();
		if(log.isDebugEnabled())
		{
			log.debug("Setting Value for Field : " + beanFieldName + " with value : " + value);
		}
		Method method = beanClass.getMethod(methodNameMap.get(beanFieldName), methodParameterTypeClass.get(beanFieldName));
		method.invoke(obj, value);
		if(!ignoreFields.isEmpty() && ignoreFields.stream().anyMatch(ignoreField -> ignoreField.equalsIgnoreCase(beanFieldName))) {
			log.debug("ignoreFields contain fieldName. Reseting for Field : " + beanFieldName + " with value : ");
			method.invoke(obj, "");	
		}
	}
	
	private Object removeByteOrderMark(Object obj) 
	{
		String s = obj.toString();
		s = s.substring(1);
		return (Object) s;
	}

	private void loadSetterMethod(Object obj)
	{
		Class beanClass = obj.getClass();
		methodNameMap = new HashMap<String, String>();

		Method [] availableMethodArray = beanClass.getMethods();

		for(int i = 0; i < availableMethodArray.length; i++)
		{
			Method tempMethod = availableMethodArray[i];
			String methodName = tempMethod.getName();

			if(methodName.toLowerCase().startsWith("set"))
			{
				String variableName = tempMethod.getName().substring(tempMethod.getName().indexOf("set") + 3);
				variableName = variableName.replaceFirst(variableName.charAt(0) + "", (variableName.charAt(0) + "").toLowerCase());

				methodNameMap.put(variableName, methodName);
				methodParameterType.put(variableName, getParameterType(tempMethod));
				methodParameterTypeClass.put(variableName, getClassObject(tempMethod));
			}
		}
	}

	protected String getParameterType(Method method)
	{
		Class [] parameterTypeClassArray = method.getParameterTypes();

		String parameterTypeName = PARA_STRING;
		for(int i = 0; i < parameterTypeClassArray.length; i++)
		{
			Class tempClass = parameterTypeClassArray[i];

			if(log.isDebugEnabled())
			{
				log.debug("Parameter Object " + tempClass.getName());
			}

			String tempClassName = tempClass.getName();
			if(tempClassName.equals("int") ||
					tempClassName.equals("java.lang.Integer"))
			{
				parameterTypeName = PARA_INTEGER;
			}
			else if(tempClassName.equals("double") ||
					tempClassName.equals("java.lang.Double"))
			{
				parameterTypeName = PARA_DOUBLE;
			}
			else if(tempClassName.equals("long") ||
					tempClassName.equals("java.lang.Long"))
			{
				parameterTypeName = PARA_LONG;
			}
		}

		return parameterTypeName;
	}

	protected Class getClassObject(Method method)
	{
		Class [] parameterTypeClassArray = method.getParameterTypes();

		for(int i = 0; i < parameterTypeClassArray.length; i++)
		{
			Class tempClass = parameterTypeClassArray[i];

			return tempClass;
		}

		return null;
	}

	public void setBeanFieldNameIndex(Map<String, Integer> beanFieldNameIndex) {
		this.beanFieldNameIndex = beanFieldNameIndex;
	}

	public void setBeanClass(Object beanClass) {
		this.beanClass = beanClass;
	}

	public void setSourceFile(SourceFile sourceFile) {
		this.sourceFile = sourceFile;
	}

	public void setSourcePathField(String sourcePathField) {
		this.sourcePathField = sourcePathField;
	}
	
	

	public String getSourceFullPathField() {
		return sourceFullPathField;
	}

	public void setSourceFullPathField(String sourceFullPathField) {
		this.sourceFullPathField = sourceFullPathField;
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		if(sourcePathField != null) {
			Assert.notNull(sourcePathField, "sourcePathField cannot be null");
			Assert.notNull(sourceFile, "sourceFile cannot be null");
		}
		if(sourceFullPathField != null) {
			Assert.notNull(sourceFullPathField, "sourceFullPathField cannot be null");
			Assert.notNull(sourceFile, "sourceFile cannot be null");	
		}
		Assert.notNull(beanClass, "beanClass cannot be null");
		Assert.notNull(beanFieldNameIndex, "beanFieldNameIndex cannot be null");
	}

	public void setReturnEmptyObject(boolean returnEmptyObject) {
		this.returnEmptyObject = returnEmptyObject;
	}

	public void setThrowErrors(boolean throwErrors) {
		this.throwErrors = throwErrors;
	}

	public boolean isStrictFieldCheck() {
		return strictFieldCheck;
	}

	public void setStrictFieldCheck(boolean strictFieldCheck) {
		this.strictFieldCheck = strictFieldCheck;
	}

	public List<String> getIgnoreFields() {
		return ignoreFields;
	}

	public void setIgnoreFields(List<String> ignoreFields) {
		this.ignoreFields = ignoreFields;
	}
}
