import org.jetbrains.kotlin.gradle.plugin.mpp.pm20.util.archivesName

plugins {
    id("com.google.devtools.ksp")
    // REST Docs 문서 빌드용
    id("org.asciidoctor.jvm.convert") version "4.0.2"
    id("com.epages.restdocs-api-spec") version "0.19.2"
}


tasks.getByName("bootJar") {
    enabled = true
    archivesName.set("we-letters")
    version = "0.0.2"
}

tasks.getByName("jar") {
    enabled = false
}

dependencyManagement {
    val springCloudAwsDependenciesVersion: String by project
    imports {
        mavenBom("io.awspring.cloud:spring-cloud-aws-dependencies:$springCloudAwsDependenciesVersion")
    }
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // Spring Security
    implementation("org.springframework.boot:spring-boot-starter-security")

    /** Secret Manager **/
    implementation("io.awspring.cloud:spring-cloud-aws-starter-secrets-manager")

    /** OpenFeign querydsl **/
    implementation("io.github.openfeign.querydsl:querydsl-jpa:6.11")
    ksp("io.github.openfeign.querydsl:querydsl-ksp-codegen:6.11")
    annotationProcessor("io.github.openfeign.querydsl:querydsl-apt:6.11:jakarta")
    implementation("org.bgee.log4jdbc-log4j2:log4jdbc-log4j2-jdbc4:1.16")

    // JWT 라이브러리 (jjwt)
    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")

    /** Mysql **/
    runtimeOnly("com.mysql:mysql-connector-j")

    /** Spring Boot Test **/
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    /** Spring Boot Security Test **/
    testImplementation("org.springframework.security:spring-security-test")

    /** Rest Docs **/
    testImplementation("org.springframework.restdocs:spring-restdocs-mockmvc")
    testImplementation("com.epages:restdocs-api-spec-mockmvc:0.19.2")


    /** h2 database **/
    testImplementation("com.h2database:h2")
}

kotlin {
    sourceSets.main {
        kotlin.srcDir("build/generated/kapt/main")
    }
}

tasks.register("prepareKotlinBuildScriptModel") {}

/**
 *  API 문서 자동화 (Spring ReDocs)
 */
// 문서 스니펫이 생성될 디렉토리
val snippetsDir by extra { file("build/generated-snippets") }

tasks.test {
    useJUnitPlatform()
    // 테스트 실행 시 스니펫이 생성될 디렉토리를 설정함
    outputs.dir(snippetsDir)
}

openapi3 {
    // 테스트 서버 도메인 설정
    setServer("http://localhost:8003")
    title = "디스탯 API Documentation"
    description = "운영되고 있는 서버의 전체적인 API 명세서 입니다.<br>해당 문서는 테스트코드 결과에 따른 산출물로 현행화가 지속적으로 이뤄지는 부분이니 참고바랍니다."
    version = "v1.0.0"
    format = "json"

    outputDirectory = "build/resources/main/static/docs"
    outputFileNamePrefix = "openapi3"
}

tasks.named("build") {
    dependsOn("openapi3")
}
