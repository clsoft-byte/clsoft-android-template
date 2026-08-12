# CLSoft Android Template

Proyecto Android de ejemplo para probar los reusable workflows de:

```text
clsoft-byte/clsoft-android-workflows@v1
```

La app esta hecha con Jetpack Compose y consume la API publica de JSONPlaceholder:

```text
https://jsonplaceholder.typicode.com/posts
```

Muestra una lista de posts y al seleccionar un elemento abre su detalle.

## Que Prueba

- CI con Detekt, Android Lint, unit tests, JaCoCo y build debug.
- Security con Gitleaks y SBOM CycloneDX.
- Build debug con artifact.
- Deploy Dev a Firebase App Distribution.
- Deploy QA a Firebase App Distribution.
- Release production con APK/AAB y firma opcional.
- Full pipeline manual con banderas apagadas por default.
- Flavors `dev`, `qa` y `prod` con recursos separados.
- Jetpack Compose con Material 3.
- Consumo HTTP de una API publica sin autenticacion.
- Lista y detalle con estado de carga, error y retry.
- Unit tests de repositorio y ViewModel.
- Configuracion basica de Android Lint y Detekt.

## Estructura

```text
app/src/main/kotlin/com/clsoft/workflowstemplate/data
app/src/main/kotlin/com/clsoft/workflowstemplate/domain
app/src/main/kotlin/com/clsoft/workflowstemplate/ui
app/src/main/kotlin/com/clsoft/workflowstemplate/ui/theme
```

## Ejecutar Localmente

El repo ya incluye Gradle Wrapper:

```bash
./gradlew assembleDevDebug
```

Para validar lo mismo que CI:

```bash
./gradlew testDevDebugUnitTest lintDevDebug detekt jacocoTestReport --stacktrace --no-daemon --no-watch-fs
```

Para validar QA/release/SBOM:

```bash
./gradlew assembleQaRelease assembleProdRelease bundleProdRelease cyclonedxBom --stacktrace --no-daemon --no-watch-fs
```

## Ramas De Prueba

Si quieres probar todos los triggers:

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

El workflow decodifica `STORE_FILE_BASE64` y expone estas variables para Gradle:

```text
ANDROID_SIGNING_STORE_FILE
ANDROID_SIGNING_STORE_PASSWORD
ANDROID_SIGNING_KEY_ALIAS
ANDROID_SIGNING_KEY_PASSWORD
```

Si esos secrets existen, `assembleProdRelease` y `bundleProdRelease` usan la firma de CI. Si no existen, el template usa debug signing como fallback para permitir pruebas locales.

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
JsonPlaceholderPostsRepositoryTest
PostsViewModelTest
```

Estas pruebas validan mapeo de datos, ordenamiento, estado de carga, seleccion de detalle y manejo de errores.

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
