package com.example.pollai.benchmark.application;

import com.example.pollai.*;

import com.example.pollai.common.dto.RegisterRequest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.ui.ExtendedModelMap;
import static org.junit.jupiter.api.Assertions.*;

public class ApplicationCoverageTestBenchmark {

    @Test
    public void mainPagesReturnTheirTemplates() {
        MainController controller = new MainController();
        assertEquals("homepage", controller.homepage());
        assertEquals("choose-plan", controller.choosePlan());
        assertEquals("login", controller.loginpage());
        assertEquals("talk-to-us", controller.talkToUs());
        assertEquals("our-story", controller.ourStory());
        assertEquals("our-solutions", controller.ourSolutions());
        assertEquals("privacy", controller.privacy());
    }

    @Test
    public void registerPageAddsANewUserToTheModel() {
        MainController controller = new MainController();
        ExtendedModelMap model = new ExtendedModelMap();
        assertEquals("registeruser", controller.registerPage(model));
        assertInstanceOf(RegisterRequest.class, model.getAttribute("user"));
    }

    @Test
    public void applicationCreatesRestTemplateBean() throws Exception {
        PollAiApplication application = new PollAiApplication();
        java.lang.reflect.Method restTemplateMethod =
            PollAiApplication.class.getDeclaredMethod("restTemplate");
        restTemplateMethod.setAccessible(true);
        assertNotNull(restTemplateMethod.invoke(application));
    }

    @Test
    public void servletInitializerAddsApplicationSource() {
        class TestServletInitializer extends ServletInitializer {

            SpringApplicationBuilder configureApplication(SpringApplicationBuilder builder) {
                return configure(builder);
            }
        }
        SpringApplicationBuilder builder = new SpringApplicationBuilder();
        assertSame(builder, new TestServletInitializer().configureApplication(builder));
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_mainPagesReturnTheirTemplates() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::mainPagesReturnTheirTemplates, this.description("mainPagesReturnTheirTemplates"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_registerPageAddsANewUserToTheModel() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::registerPageAddsANewUserToTheModel, this.description("registerPageAddsANewUserToTheModel"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_applicationCreatesRestTemplateBean() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::applicationCreatesRestTemplateBean, this.description("applicationCreatesRestTemplateBean"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_servletInitializerAddsApplicationSource() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::servletInitializerAddsApplicationSource, this.description("servletInitializerAddsApplicationSource"));
        }

        private ApplicationCoverageTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new ApplicationCoverageTestBenchmark();
        }

        @java.lang.Override
        public ApplicationCoverageTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
