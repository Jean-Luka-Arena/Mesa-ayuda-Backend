package ar.psa.mesaayuda;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/HU-01.feature")
@SelectClasspathResource("features/HU-02.feature")
@SelectClasspathResource("features/HU-03.feature")
@SelectClasspathResource("features/HU-04.feature")
@SelectClasspathResource("features/HU-05.feature")
@SelectClasspathResource("features/HU-06.feature")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "ar.psa.mesaayuda")
public class CucumberTest {
}
