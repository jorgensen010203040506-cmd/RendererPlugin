plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    val nameId = "com.movtery.zalithplugin.renderer"

    namespace = nameId
    compileSdk = 34

    signingConfigs {
        create("release") {
            keyAlias = "key0"
            keyPassword = "ZALITH_RENDERER_PLUGIN"
            storeFile = file("plugin-key.jks")
            storePassword = "ZALITH_RENDERER_PLUGIN"
        }
    }

    defaultConfig {
        applicationId = nameId
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        // Só arm64 (celulares modernos)
        ndk {
            abiFilters += "arm64-v8a"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Sem isso o APK sai "unsigned" e o Android não deixa instalar
            signingConfig = signingConfigs.getByName("release")
        }
        configureEach {
            // Nome do app instalado
            resValue("string", "app_name", "Mobilefast Plugin")
            // Sufixo do pacote (precisa ser único)
            applicationIdSuffix = ".mobilefast"

            // Descrição que aparece no launcher
            manifestPlaceholders["des"] = "Renderizador otimizado para Minecraft 1.7.10"
            // Formato: Nome:biblioteca do renderizador:biblioteca EGL
            manifestPlaceholders["renderer"] = "Mobilefast:libgl4es_114.so:libEGL.so"

            // Variáveis de ambiente (chave=valor, separadas por ":")
            // Para testar GLES 3 depois, troque para opengles3 / LIBGL_ES=3
            manifestPlaceholders["pojavEnv"] = mutableMapOf<String, String>().apply {
                put("POJAV_RENDERER", "opengles2")
                put("LIBGL_ES", "2")
                put("LIBGL_NOERROR", "1")
                put("LIBGL_USEVBO", "0")
                put("LIBGL_NOVAOCACHE", "1")
                put("LIBGL_LOGSHADERERROR", "1")
            }.run {
                var env = ""
                forEach { (key, value) ->
                    env += "$key=$value:"
                }
                env.dropLast(1)
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
}
