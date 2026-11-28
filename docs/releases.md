# Release HouseIMS on GitHub

## Set up signing once

1. In Android Studio, choose **Build → Generate Signed Bundle / APK → APK**. Use your existing HouseIMS release keystore, or choose **Create new** for the first release. Save the keystore outside the project. Back up the keystore, alias, and passwords privately. Android uses the signing certificate to recognize future updates. [Android app signing](https://developer.android.com/studio/publish/app-signing)
2. Open **Settings → Secrets and variables → Actions → New repository secret** in the HouseIMS GitHub repository. Add the four values below. [HouseIMS Actions secrets](https://github.com/iReaching/HouseIMS/settings/secrets/actions)

   | Secret | Value |
   | --- | --- |
   | `ANDROID_KEYSTORE_BASE64` | Base64 contents of the release keystore |
   | `ANDROID_STORE_PASSWORD` | Keystore password |
   | `ANDROID_KEY_ALIAS` | Key alias selected in Android Studio |
   | `ANDROID_KEY_PASSWORD` | Password for that alias (may match the keystore password) |

   To copy the Base64 value in PowerShell, substitute your keystore path and run:

   ```powershell
   [Convert]::ToBase64String([IO.File]::ReadAllBytes('C:\path\to\HouseIMS.jks')) | Set-Clipboard
   ```

   Paste it directly into the secret field, then clear the clipboard with `Set-Clipboard -Value ''`. The encoded value contains the private keystore.

## Build and publish

1. Commit and push the workflow and the app code to `main`. For the first release, the current `versionName = "1.0"` and `versionCode = 1` are ready to use. For later releases, increment both in [app/build.gradle.kts](../app/build.gradle.kts) before tagging.
2. From the commit you want to release, push a tag matching `v` plus the app's version name:

   ```powershell
   git tag v1.0
   git push origin v1.0
   ```

3. Watch **Actions → Build release APK**. It runs local unit tests and lint, builds the release variant, signs it, and verifies the APK. If signing fails because a secret is missing, add the secret and rerun the failed job.
4. Open **Releases**, edit the draft named **HouseIMS v1.0**, check that **HouseIMS-v1.0.apk** appears under **Assets**, then click **Publish release**. Your family can download that APK from the release page. [HouseIMS releases](https://github.com/iReaching/HouseIMS/releases)

## Upload an APK manually

For a one-off release, complete Android Studio's signing wizard with the **release** build variant and use **Locate** to find the signed APK. On GitHub, open **Releases → Draft a new release**, select or create the version tag, drag the signed APK into the assets area, and publish. For an existing editable release, open **Edit** and attach the file there. [GitHub release instructions](https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository)

If a phone already has the Android Studio debug build, its signing certificate usually differs from the release certificate. Android blocks an in-place update across those certificates. Uninstalling HouseIMS erases that installation's local inventory, so preserve any entries you need before switching builds.
