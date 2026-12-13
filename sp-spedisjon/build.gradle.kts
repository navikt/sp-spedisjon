plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spedisjon.api.AppKt"
}

dependencies {
    api(libs.tbd.libs.naisful.app)
    api(libs.tbd.libs.naisful.postgres)

    api(libs.ktor.server.auth)
    api(libs.ktor.server.auth.jwt)

    api(libs.flyway.database.postgresql)
    implementation(libs.sp.libs.logging)
    implementation(libs.hikaricp)
    implementation(libs.postgresql)
    implementation(libs.kotliquery)
    implementation(libs.jackson.module.kotlin)

    testImplementation(testFixtures(libs.sp.libs.postgres))
    testImplementation(libs.tbd.libs.naisful.test.app)
    testImplementation(libs.mockk)
}
