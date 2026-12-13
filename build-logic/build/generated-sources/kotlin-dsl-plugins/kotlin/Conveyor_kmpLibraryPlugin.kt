/**
 * Precompiled [conveyor.kmp-library.gradle.kts][Conveyor_kmp_library_gradle] script plugin.
 *
 * @see Conveyor_kmp_library_gradle
 */
public
class Conveyor_kmpLibraryPlugin : org.gradle.api.Plugin<org.gradle.api.Project> {
    override fun apply(target: org.gradle.api.Project) {
        try {
            Class
                .forName("Conveyor_kmp_library_gradle")
                .getDeclaredConstructor(org.gradle.api.Project::class.java, org.gradle.api.Project::class.java)
                .newInstance(target, target)
        } catch (e: java.lang.reflect.InvocationTargetException) {
            throw e.targetException
        }
    }
}
