package org.example

import org.example.Day04.partOne
import org.example.Day04.partTwo
import org.example.Day04.smallestNumInstructions
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

internal class Day04Test {
  val testData = listOf(
    "rgbrgbrgbr",
    "?rv",
    "o??v???y",
    "??bg?v??",
    "??b?????",
    "???",
  )
  val testDataPart2 = listOf(
    "rro??" +
        "?g" +
        "?g???" +
        "??r?????" +
        "??g?" +
        "??" +
        "yy?v?o" +
        "???v" +
        "b?g??" +
        "?y??v?or" +
        "????r?o" +
        "??" +
        "?????" +
        "?r??v?r"
  )

  @Test
  fun `smallest num instructions are 3`() {
    assertEquals(3, smallestNumInstructions("rgbrgbrgbr"))
  }

  @Test
  fun `smallest num instructions are 2`() {
    assertEquals(2, smallestNumInstructions("?rv"))
  }

  @Test
  fun `smallest num instructions are 5`() {
    assertEquals(5, smallestNumInstructions("o??v???y"))
  }

  @Test
  fun `smallest num instructions are 4`() {
    assertEquals(4, smallestNumInstructions("??bg?v??"))
  }

  @Test
  fun `smallest num instructions are 1 for single colour`() {
    assertEquals(1, smallestNumInstructions("??b?????"))
  }

  @Test
  fun `smallest num instructions are 1 for all illegible`() {
    assertEquals(1, smallestNumInstructions("???"))
  }

  @Test
  fun `test part one`() {
    assertEquals(16, partOne(testData))
  }

  @Test
  fun `test part two`() {
    assertEquals(16, partTwo(testDataPart2))
  }
}