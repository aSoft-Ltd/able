import org.gradle.api.artifacts.dsl.RepositoryHandler
import org.gradle.kotlin.dsl.maven

fun RepositoryHandler.publicRepos() {
    mavenCentral()
    google()
    maven("https://packages.jetbrains.team/maven/p/cmp/dev")
}
