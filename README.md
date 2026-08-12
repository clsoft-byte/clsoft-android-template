# Android Consumer Template

Proyecto Android minimo para probar los reusable workflows de:

```text
clsoft-byte/clsoft-android-workflows@v1
```

## Que Prueba

- CI con Detekt, Android Lint, unit tests, JaCoCo y build debug.
- Security con Gitleaks y SBOM CycloneDX.
- Build debug con artifact.
- Deploy Dev a Firebase App Distribution.
- Deploy QA a Firebase App Distribution.
- Release production con APK/AAB y firma opcional.
- Full pipeline manual con banderas apagadas por default.
- Flavors `dev`, `qa` y `prod` con recursos separados.
- Varias pruebas unitarias sobre logica de negocio simple.
- Configuracion basica de Android Lint y Detekt.

## Bootstrap

Este template no incluye Gradle Wrapper generado. Antes de subirlo como repo de prueba, genera el wrapper:

```bash
cd templates/android-consumer-template
gradle wrapper --gradle-version 8.10.2
```

Tambien puedes abrir el proyecto en Android Studio y generar/sincronizar el wrapper desde ahi.

El repo de prueba debe terminar incluyendo:

```text
gradlew
gradlew.bat
gradle/wrapper/gradle-wrapper.jar
gradle/wrapper/gradle-wrapper.properties
```

Sin esos archivos, GitHub Actions fallara porque los workflows ejecutan `./gradlew`.

## Crear Repo De Prueba

1. Crea un repo nuevo en GitHub, por ejemplo:

```text
android-workflows-consumer-template
```

2. Copia el contenido de esta carpeta al repo nuevo.

3. Genera el Gradle Wrapper.

4. Sube el proyecto:

```bash
git add .
git commit -m "Add Android workflows consumer template"
git push origin main
```

5. Crea ramas:

```bash
git checkout -b dev
git push origin dev

git checkout -b qa
git push origin qa
```

## Environments

Crea estos environments en GitHub:

```text
development
qa
production
```

## Secrets

Para CI/build/security no necesitas secrets.

Para `development`, si vas a probar Firebase Dev:

```text
FIREBASE_APP_ID
FIREBASE_SERVICE_ACCOUNT_JSON
```

Para `qa`, si vas a probar Firebase QA:

```text
FIREBASE_APP_ID
FIREBASE_SERVICE_ACCOUNT_JSON
```

Para `production`, si vas a probar firma de release:

```text
STORE_FILE_BASE64
KEYSTORE_PASSWORD
KEY_ALIAS
KEY_PASSWORD
```

Nota: en `development` y `qa` el secret se llama igual (`FIREBASE_APP_ID`), pero el valor es distinto porque vive dentro de cada environment.

Si quieres probar `android-full-pipeline.yml` con `deploy_dev` o `deploy_qa` encendidos, usa secrets a nivel repo con estos nombres:

```text
FIREBASE_DEV_APP_ID
FIREBASE_QA_APP_ID
FIREBASE_SERVICE_ACCOUNT_JSON
```

Para las pruebas normales de deploy por rama, usa los workflows individuales `android-deploy-dev.yml` y `android-deploy-qa.yml`.

## Flavors

El proyecto incluye estos flavors:

```text
dev
qa
prod
```

Tasks principales:

```text
assembleDevDebug
testDevDebugUnitTest
lintDevDebug
assembleQaRelease
assembleProdRelease
bundleProdRelease
jacocoTestReport
cyclonedxBom
detekt
```

## Pruebas Incluidas

El template incluye pruebas para:

```text
GreetingTest
AppEnvironmentRegistryTest
FareCalculatorTest
```

Estas pruebas validan logica pura, seleccion de ambientes y calculos simples. La idea es que CI tenga algo real para ejecutar sin depender de servicios externos.

## Flujo Esperado

```text
PR hacia dev
  Android CI
  Android Security

push a dev
  Android CI
  Android Security
  Android Build
  Android Deploy Dev

push a qa
  Android CI
  Android Security
  Android Deploy QA

push a main o tag v*.*.*
  Android CI
  Android Security
  Android Release
```

Los artifacts quedan en:

```text
GitHub > Actions > workflow run > Artifacts
```
