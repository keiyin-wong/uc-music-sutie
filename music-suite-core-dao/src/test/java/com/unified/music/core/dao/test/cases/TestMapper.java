package com.unified.music.core.dao.test.cases;

import java.sql.SQLException;

public interface TestMapper<T> {

    public T prepareDummy() throws SQLException;

    public void cleanupDummy(T dummy) throws SQLException;

}
