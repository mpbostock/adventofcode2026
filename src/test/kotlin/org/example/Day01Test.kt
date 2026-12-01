package org.example

import org.example.Day01.partOne
import org.example.Day01.partTwo
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

internal class Day01Test {
  val testData = listOf(
    "57",
    "57",
    "55",
    "57",
    "76",
    "78",
    "57",
    "45",
    "43",
    "78",
    "43",
    "76",
    "43",
    "78",
    "57",
    "45",
    "57",
    "76",
    "43",
    "43",
    "76",
  )

  @Test
  fun `test part one`() {
    assertEquals(186276, partOne(testData))
  }

  @Test
  fun `test part two`() {
    assertEquals(193050, partTwo(testData))
  }

}