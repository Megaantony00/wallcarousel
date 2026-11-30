// SPDX-License-Identifier: GPL-3.0-or-later
package com.wallcarousel.app.update

import org.junit.Assert.assertEquals
import org.junit.Test

class UpdateNotesTest {
  @Test
  fun includesEveryNewerReleaseInApiOrder() {
    val notes = cumulativeNotes(
      releases = listOf(
        ReleaseNotesEntry("v1.15", "1.15 notes"),
        ReleaseNotesEntry("v1.14", "1.14 notes"),
        ReleaseNotesEntry("v1.13", "1.13 notes"),
      ),
      installedVersion = "1.13",
    )

    assertEquals("1.15 notes\n\n1.14 notes", notes)
  }

  @Test
  fun skipsBlankBodiesAndOldReleases() {
    val notes = cumulativeNotes(
      releases = listOf(
        ReleaseNotesEntry("v1.15", "  "),
        ReleaseNotesEntry("v1.14", "1.14 notes"),
        ReleaseNotesEntry("v1.12", "old notes"),
      ),
      installedVersion = "1.13",
    )

    assertEquals("1.14 notes", notes)
  }

  @Test
  fun sameVersionIsNotRepeated() {
    val notes = cumulativeNotes(
      releases = listOf(ReleaseNotesEntry("1.14", "1.14 notes")),
      installedVersion = "v1.14",
    )

    assertEquals("", notes)
  }
}
