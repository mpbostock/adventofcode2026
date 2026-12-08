package org.example

import org.example.Day05.AppendButton
import org.example.Day05.BackspaceButton
import org.example.Day05.DivideButton
import org.example.Day05.MultiplyButton
import org.example.Day05.OctalButton
import org.example.Day05.ReplaceButton
import org.example.Day05.partOne
import org.example.Day05.partTwo
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

internal class Day05Test {
  val testData = listOf(
    "[9] [*9] [/2] [1->9] [oct] [bksp]"
  )

  @Test
  fun `append button returns value if displayed value is 0`() {
    assertEquals(3, AppendButton(3).press(0))
  }

  @Test
  fun `append button returns value appended to displayed value if displayed value is not 0`() {
    assertEquals(33, AppendButton(3).press(3))
  }

  @Test
  fun `multiply button returns 0 if displayed value is 0`() {
    assertEquals(0, MultiplyButton(11).press(0))
  }

  @Test
  fun `multiply button returns displayed value multiplied by value if displayed value is not 0`() {
    assertEquals(1353, MultiplyButton(11).press(123))
  }

  @Test
  fun `divide button returns 0 if displayed value is 0`() {
    assertEquals(0, DivideButton(7).press(0))
  }

  @Test
  fun `divide button returns displayed value divided by value if displayed value is not 0`() {
    assertEquals(16, DivideButton(7).press(118))
    assertEquals(2, DivideButton(7).press(16))
  }

  @Test
  fun `replace button replaces 0 with new value if displayed value is 0`() {
    assertEquals(8, ReplaceButton(0, 8).press(0))
  }

  @Test
  fun `replace button replaces all instances of old value with new value`() {
    assertEquals(808, ReplaceButton(1, 8).press(101))
  }

  @Test
  fun `octal button returns displayed values as octal representation`() {
    assertEquals(173, OctalButton.press(123))
    assertEquals(255, OctalButton.press(173))
    assertEquals(0, OctalButton.press(0))
  }

  @Test
  fun `backspace button removes last digit from displayed value`() {
    assertEquals(26, BackspaceButton.press(261))
    assertEquals(2, BackspaceButton.press(26))
  }

  @Test
  fun `backspace button returns 0 if only one digit`() {
    assertEquals(0, BackspaceButton.press(2))
    assertEquals(0, BackspaceButton.press(0))
  }

  @Test
  fun `test part one`() {
    assertEquals(4268, partOne(testData))
  }

  @Test
  fun `test part two`() {
    assertEquals(35332647, partTwo(testData))
  }

}