package ch.abwesend.privatecontacts.view.initialization

import ch.abwesend.privatecontacts.R

/**
 * Contains release notes for each version of the app.
 * The list should be sorted by version code in descending order (newest first).
 */
object ReleaseNotes {
    fun getReleaseNotesBetween(fromVersion: Int, toVersion: Int): List<ReleaseNote> {
        return releaseNotes
            .filter { it.versionCode in fromVersion..toVersion }
            .sortedByDescending { it.versionCode }
    }

    private val releaseNotes = listOf(
        ReleaseNote(
            versionCode = 84,
            textResourceIds = listOf(R.string.release_notes_v84_1, R.string.release_notes_v84_2)
        ),
        ReleaseNote(
            versionCode = 85,
            textResourceIds = listOf(R.string.release_notes_v85)
        ),
        ReleaseNote(
            versionCode = 87,
            textResourceIds = listOf(R.string.release_notes_v87)
        ),
        ReleaseNote(
            versionCode = 93,
            textResourceIds = listOf(R.string.release_notes_v93)
        ),
        ReleaseNote(
            versionCode = 101,
            textResourceIds = listOf(R.string.release_notes_v101)
        ),
        ReleaseNote(
            versionCode = 102,
            textResourceIds = listOf(R.string.release_notes_v102_1, R.string.release_notes_v102_2)
        ),
        ReleaseNote(
            versionCode = 104,
            textResourceIds = listOf(R.string.release_notes_v104)
        ),
        ReleaseNote(
            versionCode = 112,
            textResourceIds = listOf(R.string.release_notes_v111)
        ),
        ReleaseNote(
            versionCode = 113,
            textResourceIds = listOf(R.string.release_notes_v113)
        ),
        ReleaseNote(
            versionCode = 117,
            textResourceIds = listOf(R.string.release_notes_v117)
        ),
        ReleaseNote(
            versionCode = 119,
            textResourceIds = listOf(R.string.release_notes_v119)
        ),
        ReleaseNote(
            versionCode = 122,
            textResourceIds = listOf(R.string.release_notes_v122)
        ),
        ReleaseNote(
            versionCode = 123,
            textResourceIds = listOf(R.string.release_notes_v123_1, R.string.release_notes_v123_2)
        ),
        // Add more release notes as needed
    )
}

data class ReleaseNote(
    val versionCode: Int,
    val textResourceIds: List<Int>
)
