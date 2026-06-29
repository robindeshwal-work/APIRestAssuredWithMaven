//package cucumber.Options;
//import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
//import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
//
//import org.junit.platform.suite.api.ConfigurationParameter;
//import org.junit.platform.suite.api.IncludeEngines;
//import org.junit.platform.suite.api.SelectClasspathResource;
//import org.junit.platform.suite.api.Suite;
//
////To resolve all these errors we need to add this dependency in pom.xml file
////        <dependency>
////    <groupId>org.junit.platform</groupId>
////    <artifactId>junit-platform-suite</artifactId>
////    <version>1.14.0</version>
////    <scope>test</scope>
////</dependency>
//
//
//    @Suite
//    @IncludeEngines("cucumber")
//    @SelectClasspathResource("features")
//    @ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepDefinitions")
//    @ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
//
//
//    public class BackupTestRunnerJunit5 {
//
//}
