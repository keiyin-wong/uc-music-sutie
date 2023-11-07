package com.unified.music.daemon.utils;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DBRepository {
	
	@Autowired
	SqlSessionFactory sqlSessionFactory;
	
	public String getSystemParaValue(String systemParaName) {
		try(SqlSession session = sqlSessionFactory.openSession()){
			return session.selectOne("com.unified.music.daemon.mybatis.DBMapper.getSystemParaValue", systemParaName);
		}
	}
}
