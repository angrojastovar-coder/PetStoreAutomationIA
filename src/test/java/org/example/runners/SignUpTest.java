package org.example.runners;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/** Runs every scenario in Features/SignUp. */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("Features/SignUp")
public class SignUpTest {
}
