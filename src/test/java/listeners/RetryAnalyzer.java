package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retries failed tests a small number of times to absorb transient issues on the
 * public automationexercise.com demo site (heavy-load pages, slow ads, etc.).
 */
public class RetryAnalyzer implements IRetryAnalyzer {

	private static final int MAX_RETRY = 2;
	private int retryCount = 0;

	@Override
	public boolean retry(ITestResult result) {
		if (retryCount < MAX_RETRY) {
			retryCount++;
			System.out.println("Retrying test '" + result.getMethod().getMethodName()
					+ "' - attempt " + (retryCount + 1));
			return true;
		}
		return false;
	}
}
