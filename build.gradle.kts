plugins {
    id("minecraft-setup")
    id("publish-setup")
}

val modId = providers.gradleProperty("modId").get()
val modName = providers.gradleProperty("modName").get()
val modGroup = providers.gradleProperty("modGroup").get()
val modAdapter = providers.gradleProperty("modAdapter").get()

buildConfig {
    packageName("$modGroup.$modId")
    buildConfigField("String", "MODID", "\"${modId}\"")
    buildConfigField("String", "MODNAME", "\"${modName}\"")
    buildConfigField("String", "VERSION", "\"${project.version}\"")
    buildConfigField("String", "GROUPNAME", "\"${modGroup}\"")
    buildConfigField("String", "MODADAPTER", "\"${modAdapter}\"")
    useKotlinOutput {
        topLevelConstants = true
        internalVisibility = false
    }
}

dependencies {
    api("space.impact:Forgelin:2.1.3")
}
