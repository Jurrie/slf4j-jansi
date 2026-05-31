package org.jurr.java.slf4j.jansi;

import java.lang.invoke.MethodHandles;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.Ansi.Color;
import org.fusesource.jansi.AnsiConsole;
import org.slf4j.Marker;
import org.slf4j.event.Level;
import org.slf4j.helpers.LegacyAbstractLogger;
import org.slf4j.helpers.MessageFormatter;

public class ConsoleLogger extends LegacyAbstractLogger
{
	private static final long serialVersionUID = 1L;

	public enum LogLevel
	{
		TRACE, DEBUG, INFO, WARN, ERROR, NONE;

		public static LogLevel fromString(final String logLevelString)
		{
			for (final LogLevel logLevel : LogLevel.values())
			{
				if (logLevel.name().equalsIgnoreCase(logLevelString))
				{
					return logLevel;
				}
			}

			return DEFAULT_LOG_LEVEL;
		}
	}

	public static final LogLevel DEFAULT_LOG_LEVEL = LogLevel.INFO;
	public static final String LOG_LEVEL_PROPERTY_KEY = MethodHandles.lookup().lookupClass().getCanonicalName() + ".level";

	private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss:SSSS");

	public ConsoleLogger(final String name)
	{
		this.name = name;
	}

	@Override
	protected String getFullyQualifiedCallerName()
	{
		// ???
		return name;
	}

	@Override
	protected void handleNormalizedLoggingCall(final Level level, final Marker marker, final String format, final Object[] argArray, final Throwable t)
	{
		final String message = argArray == null ? format : MessageFormatter.arrayFormat(format, argArray).getMessage();
		switch (level)
		{
		case TRACE:
			AnsiConsole.out().println(Ansi.ansi().fg(Color.WHITE) + nowAsString() + " " + "TRACE" + ": " + Thread.currentThread().getId() + " (" + Thread.currentThread().getName() + ") " + message + Ansi.ansi().reset());
			break;
		case DEBUG:
			AnsiConsole.out().println(Ansi.ansi().fg(Color.WHITE) + nowAsString() + " " + "DEBUG" + ": " + Thread.currentThread().getId() + " (" + Thread.currentThread().getName() + ") " + message + Ansi.ansi().reset());
			break;
		case INFO:
			AnsiConsole.out().println(nowAsString() + " " + Ansi.ansi().bold() + Ansi.ansi().fgBright(Color.WHITE) + "INFO " + Ansi.ansi().boldOff() + ": " + Thread.currentThread().getId() + " (" + Thread.currentThread().getName() + ") " + message + Ansi.ansi().reset());
			break;
		case WARN:
			AnsiConsole.out().println(nowAsString() + " " + Ansi.ansi().bold() + Ansi.ansi().fgBright(Color.YELLOW) + "WARN " + Ansi.ansi().boldOff() + ": " + Thread.currentThread().getId() + " (" + Thread.currentThread().getName() + ") " + message + Ansi.ansi().reset());
			break;
		case ERROR:
			AnsiConsole.out().println(nowAsString() + " " + Ansi.ansi().bold() + Ansi.ansi().fgBright(Color.RED) + "ERROR" + Ansi.ansi().boldOff() + ": " + Thread.currentThread().getId() + " (" + Thread.currentThread().getName() + ") " + message + Ansi.ansi().reset());
			break;
		}

		if (t != null)
		{
			t.printStackTrace(System.out);
		}
	}

	@Override
	public boolean isTraceEnabled()
	{
		return LogLevel.fromString(System.getProperty(LOG_LEVEL_PROPERTY_KEY)) == LogLevel.TRACE;
	}

	@Override
	public boolean isDebugEnabled()
	{
		return LogLevel.fromString(System.getProperty(LOG_LEVEL_PROPERTY_KEY)) == LogLevel.DEBUG || isTraceEnabled();
	}

	@Override
	public boolean isInfoEnabled()
	{
		return LogLevel.fromString(System.getProperty(LOG_LEVEL_PROPERTY_KEY)) == LogLevel.INFO || isDebugEnabled();
	}

	@Override
	public boolean isWarnEnabled()
	{
		return LogLevel.fromString(System.getProperty(LOG_LEVEL_PROPERTY_KEY)) == LogLevel.WARN || isInfoEnabled();
	}

	@Override
	public boolean isErrorEnabled()
	{
		return LogLevel.fromString(System.getProperty(LOG_LEVEL_PROPERTY_KEY)) == LogLevel.ERROR || isWarnEnabled();
	}

	private static String nowAsString()
	{
		return DATE_TIME_FORMATTER.format(LocalDateTime.now());
	}
}