package org.jurr.java.slf4j.jansi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.jurr.java.slf4j.jansi.ConsoleLogger.DEFAULT_LOG_LEVEL;
import static org.jurr.java.slf4j.jansi.ConsoleLogger.LOG_LEVEL_PROPERTY_KEY;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.jurr.java.slf4j.jansi.ConsoleLogger.LogLevel;

class ConsoleLoggerTest
{
	@AfterEach
	void clearLogLevelProperty()
	{
		System.clearProperty(LOG_LEVEL_PROPERTY_KEY);
	}

	@Test
	void testReadmeValues()
	{
		assertEquals("org.jurr.java.slf4j.jansi.ConsoleLogger.level", LOG_LEVEL_PROPERTY_KEY, "Log level property key should be 'org.jurr.java.slf4j.jansi.ConsoleLogger.level', or README.md should be updated");
		assertEquals(LogLevel.INFO, DEFAULT_LOG_LEVEL, "Default log level should be INFO, or README.md should be updated");
		assertEquals("TRACE", LogLevel.TRACE.name(), "Log level name should be 'TRACE', or README.md should be updated");
		assertEquals("DEBUG", LogLevel.DEBUG.name(), "Log level name should be 'DEBUG', or README.md should be updated");
		assertEquals("INFO", LogLevel.INFO.name(), "Log level name should be 'INFO', or README.md should be updated");
		assertEquals("WARN", LogLevel.WARN.name(), "Log level name should be 'WARN', or README.md should be updated");
		assertEquals("ERROR", LogLevel.ERROR.name(), "Log level name should be 'ERROR', or README.md should be updated");
		assertEquals("NONE", LogLevel.NONE.name(), "Log level name should be 'NONE', or README.md should be updated");
	}

	@Test
	void testIsTraceEnabled()
	{
		// Default log level is INFO
		assertLogLevels(false, false, true, true, true);

		System.setProperty(LOG_LEVEL_PROPERTY_KEY, LogLevel.TRACE.name());
		assertLogLevels(true, true, true, true, true);

		System.setProperty(LOG_LEVEL_PROPERTY_KEY, LogLevel.DEBUG.name());
		assertLogLevels(false, true, true, true, true);

		System.setProperty(LOG_LEVEL_PROPERTY_KEY, LogLevel.INFO.name());
		assertLogLevels(false, false, true, true, true);

		System.setProperty(LOG_LEVEL_PROPERTY_KEY, LogLevel.WARN.name());
		assertLogLevels(false, false, false, true, true);

		System.setProperty(LOG_LEVEL_PROPERTY_KEY, LogLevel.ERROR.name());
		assertLogLevels(false, false, false, false, true);

		System.setProperty(LOG_LEVEL_PROPERTY_KEY, LogLevel.NONE.name());
		assertLogLevels(false, false, false, false, false);

		// Should fall back to default log level (INFO)
		System.setProperty(LOG_LEVEL_PROPERTY_KEY, "INVALID_LOG_LEVEL");
		assertLogLevels(false, false, true, true, true);
	}

	private static void assertLogLevels(final boolean traceEnabled, final boolean debugEnabled, final boolean infoEnabled, final boolean warnEnabled, final boolean errorEnabled)
	{
		final ConsoleLogger logger = new ConsoleLogger("TestLogger");
		assertEquals(traceEnabled, logger.isTraceEnabled(), "isTraceEnabled() should return " + traceEnabled);
		assertEquals(debugEnabled, logger.isDebugEnabled(), "isDebugEnabled() should return " + debugEnabled);
		assertEquals(infoEnabled, logger.isInfoEnabled(), "isInfoEnabled() should return " + infoEnabled);
		assertEquals(warnEnabled, logger.isWarnEnabled(), "isWarnEnabled() should return " + warnEnabled);
		assertEquals(errorEnabled, logger.isErrorEnabled(), "isErrorEnabled() should return " + errorEnabled);
	}
}
