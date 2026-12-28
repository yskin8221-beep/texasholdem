import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.compose")
}

group = "io.holdemgto.solver"
version = "1.0.0"

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    implementation(compose.foundation)
    implementation(compose.ui)
    implementation(compose.runtime)
}

kotlin {
    jvmToolchain(17)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

// Android 앱 소스 중 순수 Kotlin(공유 가능) 파일만 그대로 재사용한다.
// - Android 전용 파일(MainActivity, ViewModel, Room 등)은 포함하지 않는다.
// - GlossaryScreen/Theme은 AndroidX와 Desktop 양쪽에서 동일한 패키지명을 쓰므로
//   소스 공유가 가능합니다 (material-icons-extended는 일부러 사용하지 않았습니다).
sourceSets {
    getByName("main") {
        kotlin {
            srcDir(file("../app/src/main/java"))
            include(
                "com/holdemgto/app/model/PokerModels.kt",
                "com/holdemgto/app/model/AppTab.kt",
                "com/holdemgto/app/data/AppStrings.kt",
                "com/holdemgto/app/data/AppStringsEs.kt",
                "com/holdemgto/app/data/AppStringsPt.kt",
                "com/holdemgto/app/data/AppStringsFr.kt",
                "com/holdemgto/app/data/GlossaryData.kt",
                "com/holdemgto/app/data/GlossaryTranslations.kt",
                "com/holdemgto/app/data/GlossaryTranslationsEn.kt",
                "com/holdemgto/app/data/GlossaryTranslationsZh.kt",
                "com/holdemgto/app/data/GlossaryTranslationsJa.kt",
                "com/holdemgto/app/data/GlossaryTranslationsVi.kt",
                "com/holdemgto/app/data/GlossaryTranslationsEs.kt",
                "com/holdemgto/app/data/GlossaryTranslationsPt.kt",
                "com/holdemgto/app/data/GlossaryTranslationsFr.kt",
                "com/holdemgto/app/data/GtoPreflopRepository.kt",
                "com/holdemgto/app/data/SolverOptions.kt",
                "com/holdemgto/app/engine/PokerEvaluator.kt",
                "com/holdemgto/app/engine/RangeParser.kt",
                "com/holdemgto/app/engine/MonteCarloSimulator.kt",
                "com/holdemgto/app/engine/PostflopGtoAdvisor.kt",
                "com/holdemgto/app/engine/HoldemNativeBridge.kt",
                "com/holdemgto/app/engine/PotOddsCalculator.kt",
                "com/holdemgto/app/ui/theme/Theme.kt",
                "com/holdemgto/app/ui/screens/GlossaryScreen.kt",
                "com/holdemgto/app/ui/screens/PotOddsScreen.kt",
                // desktopApp 자체 소스(src/main/kotlin)도 include 패턴을 통과해야 한다
                "com/holdemgto/app/desktop/Main.kt"
            )
        }
    }
}

compose.desktop {
    application {
        mainClass = "com.holdemgto.app.desktop.MainKt"
        nativeDistributions {
            targetFormats(TargetFormat.Msi, TargetFormat.Deb, TargetFormat.Dmg)
            packageName = "HoldemGTODesktopQA"
            packageVersion = "1.0.0"
            windows {
                menuGroup = "Holdem GTO"
                upgradeUuid = "8f3c2d6a-9b1e-4f57-8a2c-5d3e7b91c0a4"
            }
        }
    }
}

tasks.withType<JavaExec> {
    // --qa 헤드리스 검증은 창을 띄우지 않으므로 CI/터미널에서 바로 종료된다
    standardInput = System.`in`
    // 콘솔에서 한글 QA 로그가 깨지지 않도록 UTF-8로 고정한다
    jvmArgs("-Dfile.encoding=UTF-8")
}
