plugins {
    // Appliquer le plugin Java pour gérer les sources et les tests
    application
}

repositories {
    // Utilise Maven Central pour résoudre les dépendances
    mavenCentral()
}

dependencies {
    // Exemple de dépendance, tu peux ajouter les tiennes
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.0")
}

testing {
    suites {
        // Configurer le test suite intégré
        val test by getting(JvmTestSuite::class) {
            // Utilise le framework de test JUnit Jupiter
            useJUnitJupiter("5.10.3")
        }
    }
}

// Appliquer une chaîne d'outils Java spécifique pour faciliter le travail sur différents environnements
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    // Définir la classe principale pour l'application
    mainClass = "Analyseur/Analyseur"
}

// Ajouter la tâche Javadoc pour générer la documentation
tasks.register("generateJavadoc", Javadoc::class) {
    // Spécifie les fichiers source à inclure
    source = sourceSets["main"].allJava
    classpath = sourceSets["main"].compileClasspath
    destinationDir = file("$buildDir/docs/javadoc")

    // Ajouter des options pour la tâche Javadoc
    options {
        // Titre personnalisé pour la Javadoc
        header = "My Project API Documentation"
        // Désactiver le contrôle de doclint et activer l'option quiet
        encoding = "UTF-8" // Utilisation correcte de 'encoding'
    }
}

