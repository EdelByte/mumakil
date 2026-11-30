package sh.edelbyte.gradle

import com.google.cloud.tools.jib.gradle.JibExtension
import com.google.cloud.tools.jib.gradle.JibTask
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType

class JibCorePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.pluginManager.apply("java")
        project.pluginManager.apply("com.google.cloud.tools.jib")

        project.extensions.configure<JibExtension> {
            from.image = from.image ?: DOCKER_JRE_BASE_IMAGE

            container.jvmFlags = container.jvmFlags + listOf(
                "-Djava.security.egd=file:/dev/urandom",
                "-XX:+HeapDumpOnOutOfMemoryError",
                "-XX:HeapDumpPath=/local",
                "-XX:MaxRAMPercentage=40"
            )
        }

        project.tasks.withType<JibTask>().configureEach {
            // Discard the configuration cache for image invocations instead of failing serialization.
            notCompatibleWithConfigurationCache(
                "Jib 3.5.4 retains Project state: https://github.com/GoogleContainerTools/jib/issues/3132"
            )
        }
    }
}
