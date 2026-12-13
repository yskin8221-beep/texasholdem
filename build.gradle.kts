plugins {
    id("com.android.application") version "8.6.1" apply false
    // Kotlin 버전 통일 (1.9.24): Compose 컴파일러 1.5.14가 Maven Central/Google에 있고,
    // 1.9.25용 1.5.15는 JetBrains Space에만 있어 데스크탑 빌드가 막혔기 때문이다.
    id("org.jetbrains.kotlin.android") version "1.9.24" apply false
    id("org.jetbrains.kotlin.jvm") version "1.9.24" apply false
    id("com.google.devtools.ksp") version "1.9.24-1.0.20" apply false
    // Desktop QA 모듈(:desktopApp)용 Compose Multiplatform 1.6.11 (Kotlin 1.9.24 + 컴파일러 1.5.14, Central 배포본)
    id("org.jetbrains.compose") version "1.6.11" apply false
}
