package com.unified.music.profile.dao.test.cases;

import java.sql.SQLException;

public interface TestMapper<T> {

    public T prepareDummy() throws SQLException;

    public void cleanupDummy(T dummy) throws SQLException;

}
