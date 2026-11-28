---
name: prepare-release
description: >
  Use this skill when the user asks to prepare release notes, add an in-app
  changelog, create F-Droid release metadata, or prepare a new app release.
---

# Prepare Release Notes

Use this workflow when the user asks to prepare release notes, an in-app changelog, or F-Droid release metadata.

## 1. Determine the release version

1. Inspect the uncommitted changes to `app/build.gradle` and compare the current working-tree values of `versionCode` and `versionName` with their committed values.
2. If both values have been changed in the uncommitted changes, use the working-tree values as the new release version without asking the user to repeat them.
3. Otherwise, ask the user what the new `versionCode` and `versionName` should be. Ask for both values together and wait for the answer.
4. Do not edit `versionCode` or `versionName` as part of this skill unless the user explicitly asks for that too.

## 2. Determine what changed

1. Use the current conversation and relevant uncommitted changes to determine the user-facing changes in the release.
2. If the release changes are already known with enough detail to write accurate notes, do not ask the user to repeat them.
3. Otherwise, ask the user what changed in this release and wait for the answer.
4. Turn the changes into concise, user-facing release-note entries. Do not mention implementation details unless they matter to users.

## 3. Add in-app release notes

For every release-note entry, add a string resource to each of these five locale files:

- `app/src/main/res/values/strings.xml` - English
- `app/src/main/res/values-de/strings.xml` - German
- `app/src/main/res/values-es/strings.xml` - Spanish
- `app/src/main/res/values-fr/strings.xml` - French
- `app/src/main/res/values-it/strings.xml` - Italian

Use `release_notes_v{versionCode}` for one entry. For multiple entries, use `release_notes_v{versionCode}_1`, `release_notes_v{versionCode}_2`, and so on. Add natural translations in every locale, preserve the surrounding XML style, and escape apostrophes where Android string resources require it.

Add the corresponding `ReleaseNote` to the release-note list in `app/src/main/java/ch/abwesend/privatecontacts/view/initialization/ReleaseNotes.kt`, immediately before its placeholder comment. Reference every new string resource in release-note order.

## 4. Add F-Droid release metadata

Create `fastlane/metadata/android/en-US/changelogs/{versionCode}.txt`.

- Put the `versionName` on the first line, matching the format used by the existing changelog files.
- Summarize the same user-facing changes in English below it.
- Keep the text concise and consistent with the in-app notes.

## 5. Verify

- Confirm the version code is identical in the filename, resource names, and `ReleaseNotes.kt`.
- Confirm all five locale files contain the same complete set of resource names.
- Confirm the F-Droid changelog uses the selected version name and describes all release topics.
- Run only checks directly relevant to files changed by this workflow. Do not commit the changes.