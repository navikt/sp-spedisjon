plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spedisjon.async.AppKt"
}

dependencies {
    implementation(libs.rapids.and.rivers)
    api(libs.flyway.database.postgresql)
    implementation(libs.hikaricp)
    implementation(libs.postgresql)
    implementation(libs.kotliquery)
    implementation(libs.jackson.module.kotlin)
    implementation(libs.sp.libs.logging)

    api(libs.tbd.libs.azure.token.client.default)
    api(libs.tbd.libs.retry)
    api(libs.tbd.libs.speed.client)

    testImplementation(libs.tbd.libs.postgres.testdatabaser)
    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(libs.mockk)
}
