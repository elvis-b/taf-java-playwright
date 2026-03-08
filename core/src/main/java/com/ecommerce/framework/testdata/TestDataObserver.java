package com.ecommerce.framework.testdata;

/**
 * TestDataObserver is responsible for observing test execution and performing necessary actions related to test data management.
 * It can be used to track the creation and cleanup of test data, ensuring that tests do not interfere with each other and that resources are properly managed.
 */

public interface TestDataObserver {

   void onCleanup(TestContext context);

}
