package ex1;

public class Matcher {
	public Matcher() {
	}

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		clipValue(actual, clipLimit);

		if (!isSameLength(expected, actual))
			return false;

		if (!isWithinDelta(expected, actual, delta))
			return false;

		return true;
	}

	public void clipValue(int[] value, int clipLimit){
		for (int i = 0; i < value.length; i++)
			if (value[i] > clipLimit)
				value[i] = clipLimit;
	}

	public boolean isSameLength(int[] expected, int[] actual) {
        return actual.length == expected.length;
    }

	public boolean isWithinDelta(int[] expected, int[] actual, int delta){
		for (int i = 0; i < actual.length; i++)
			if (Math.abs(expected[i] - actual[i]) > delta)
				return false;
		return true;
	}

}