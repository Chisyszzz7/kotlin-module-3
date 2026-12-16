pluginManagement {
    repositories {
        google { content { includeGroupByRegex("com[.]android.*|androidx.*|com[.]google.*") } }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google { content { includeGroupByRegex("androidx.*|com[.]android.*|com[.]google[.]android.*|com[.]google[.]testing.*") } }
        mavenCentral()
    }
}
rootProject.name = "F1Catalog"
include(":app")
