pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ProyectoFinal.5"
include(":app")
include(":feature-ListaSalud")
include(":feature-ListaItems")
include(":feature-Formulario")
include(":feature-Login")
include(":feature-ListaRecursos")
include(":feature-Configuracion")
include(":feature-Perfil")
include(":feature-ComentarioHistorial")
include(":data-core")
