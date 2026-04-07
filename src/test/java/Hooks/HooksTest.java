package Hooks;

import Base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksTest extends BaseTest {

    @Before
    public void setup() {
        initDriver();
    }

    @After
    public void tearDown() {
        quitDriver();
    }
}