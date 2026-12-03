package org.example

import org.example.Day03.partOne
import org.example.Day03.partTwo
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

internal class Day03Test {
  val testDataOneSquare = listOf(
    "#...#",
    ".....",
    ".....",
    ".....",
    "#...#",
  )
  val testData2Squares = listOf(
    "#..#",
    ".##.",
    ".##.",
    "#..#",
  )
  val testData5Squares = listOf(
    "#.#.#",
    ".....",
    "#.#.#",
    ".....",
    "#.#.#",
  )
  val testData30Squares = listOf(
    "#####",
    "#####",
    "#####",
    "#####",
    "#####",
  )
  val testData6SquaresRotated = listOf(
    "#..#..#",
    ".......",
    ".......",
    "#..#..#",
    ".......",
    ".......",
    "#..#..#",
  )
  val testData6SquaresRotated2 = listOf(
    "..#....",
    "....#..",
    ".#....#",
    "...#...",
    "#....#.",
    "..#....",
    "....#..",
  )
  val testData5SquaresRotated = listOf(
    "#.###",
    ".##.#",
    "##.##",
    ".#.#.",
    ".##.#",
  )
  val testData196SquaresRotated = listOf(
    "#######",
    "#######",
    "#######",
    "#######",
    "#######",
    "#######",
    "#######",
  )
  @Test
  fun `test part one`() {
    assertEquals(1, partOne(testDataOneSquare))
    assertEquals(2, partOne(testData2Squares))
    assertEquals(5, partOne(testData5Squares))
    assertEquals(30, partOne(testData30Squares))
  }

  @Test
  fun `test part two`() {
    assertEquals(5, partTwo(testData5SquaresRotated))
    assertEquals(6, partTwo(testData6SquaresRotated))
    assertEquals(6, partTwo(testData6SquaresRotated2))
    assertEquals(196, partTwo(testData196SquaresRotated))
  }
}