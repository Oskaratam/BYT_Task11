package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	public int validateInterval(Properties props) throws  InvalidMonitorInterval{
		String valueString;
		int value;

		valueString = props.getProperty("interval");
		if (valueString == null) {
			throw new InvalidMonitorInterval("monitor interval can't be null");
		}
		value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new InvalidMonitorInterval("monitor interval has to be more than 0");
		}
		return value;
	}

	public int validateDuration(Properties props) throws InvalidDuration{
		String valueString;
		int value;

		valueString = props.getProperty("duration");
		if (valueString == null) {
			throw new InvalidDuration("duration can't be null");
		}
		value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new InvalidDuration("duration must be more than 0");
		}
		if ((value % interval) != 0) {
			throw new InvalidDuration("duration % interval has to be 0");
		}
		return value;
	}

	public int validateDeparture(Properties props) throws InvalidDeparture {
		String valueString;
		int value;

		valueString = props.getProperty("departure");
		if (valueString == null) {
			throw new InvalidDeparture("departure offset can't be null");
		}
		value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new InvalidDeparture("departure offset has to be more than 0");
		}
		if ((value % interval) != 0) {
			throw new InvalidDeparture("departure % interval has to be 0");
		}
		return value;
	}



	public void load(Properties props) throws ConfigurationException {

		interval = validateInterval(props);

		duration = validateDuration(props);

		departure = validateDeparture(props);
	}
}
