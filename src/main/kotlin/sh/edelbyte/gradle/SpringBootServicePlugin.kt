package sh.edelbyte.gradle

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class SpringBootServicePlugin : Plugin<Project> {
    override fun apply(project: Project) {

        project.pluginManager.apply("sh.edelbyte.gradle.spring-boot-base")
        // Packaging is opt-in: apply jib-core for container images.
        // The Spring Boot plugin (and therefore bootJar) is deliberately not applied here.

        project.dependencies {
            add("implementation", "org.springframework.boot:spring-boot-starter-actuator")
            add("implementation", "org.springframework.boot:spring-boot-starter-aop")
            add("implementation", "org.springframework.boot:spring-boot-starter-security")
            add("implementation", "org.springframework.boot:spring-boot-starter-web")
            add("implementation", "org.springframework.retry:spring-retry")
            add("testImplementation", "org.springframework.security:spring-security-test")
        }
    }
}
