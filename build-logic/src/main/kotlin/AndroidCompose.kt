import com.android.build.api.dsl.CommonExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

internal val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

internal fun VersionCatalog.int(alias: String): Int = findVersion(alias).get().requiredVersion.toInt()

internal fun VersionCatalog.lib(alias: String) = findLibrary(alias).get()

/** Configuration shared by the app and the library modules that use Compose. */
internal fun Project.configureAndroidCompose(android: CommonExtension<*, *, *, *, *, *>) {
    android.apply {
        compileSdk = libs.int("compileSdk")
        defaultConfig {
            minSdk = libs.int("minSdk")
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
        }
        buildFeatures {
            compose = true
        }
    }

    extensions.configure<KotlinAndroidProjectExtension> {
        compilerOptions.jvmTarget.set(JvmTarget.JVM_17)
    }

    dependencies {
        val bom = platform(libs.lib("compose-bom"))
        add("implementation", bom)
        add("implementation", libs.lib("compose-material3"))
        add("implementation", libs.lib("compose-ui"))
        add("implementation", libs.lib("compose-ui-tooling-preview"))
        add("debugImplementation", libs.lib("compose-ui-tooling"))
        add("debugImplementation", libs.lib("compose-ui-test-manifest"))
        add("testImplementation", libs.lib("junit"))
        add("androidTestImplementation", bom)
        add("androidTestImplementation", libs.lib("compose-ui-test-junit4"))
        add("androidTestImplementation", libs.lib("espresso-core"))
        add("androidTestImplementation", libs.lib("ext-junit"))
    }
}
