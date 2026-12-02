package org.example

import org.example.Day02.distanceTo
import org.example.Day02.partOne
import org.example.Day02.partTwo
import org.example.Day02.rearrangeWaypoints
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

internal class Day02Test {
  val partOneData = listOf("obbvb")
  val partOneData2 = listOf("roygbv")
  val partOneData3 = listOf("vbgyor")
  val partOneData4 = listOf("vvvvvv")
  val partTwoData = listOf("rybryb")
  val partTwoData2 = listOf("vrvbvg")
  val partTwoData3 = listOf("groovyyoyo")
  val partTwoData4 = listOf("roygbvroygbvroygbv")

  @Test
  fun `distance to next waypoint is one`() {
    assertEquals(1, 'r'.distanceTo('o'))
    assertEquals(1, 'o'.distanceTo('y'))
    assertEquals(1, 'y'.distanceTo('g'))
    assertEquals(1, 'g'.distanceTo('b'))
    assertEquals(1, 'b'.distanceTo('v'))
  }

  @Test
  fun `distance to next waypoint in same group`() {
    assertEquals(2, 'r'.distanceTo('y'))
    assertEquals(3, 'r'.distanceTo('g'))
    assertEquals(4, 'r'.distanceTo('b'))
    assertEquals(5, 'r'.distanceTo('v'))
  }

  @Test
  fun `distance to next waypoint in next group`() {
    assertEquals(5, 'o'.distanceTo('r'))
    assertEquals(4, 'y'.distanceTo('r'))
    assertEquals(3, 'g'.distanceTo('r'))
    assertEquals(2, 'b'.distanceTo('r'))
    assertEquals(1, 'v'.distanceTo('r'))
  }

  @Test
  fun `distance to next waypoint same waypoint`() {
    assertEquals(6, 'r'.distanceTo('r'))
    assertEquals(6, 'o'.distanceTo('o'))
    assertEquals(6, 'y'.distanceTo('y'))
    assertEquals(6, 'g'.distanceTo('g'))
    assertEquals(6, 'b'.distanceTo('b'))
    assertEquals(6, 'v'.distanceTo('v'))
  }

  @Test
  fun `rearrange waypoints`() {
    assertEquals("rrbbyy", "rybryb".rearrangeWaypoints())
    assertEquals("rvvvbg", "vrvbvg".rearrangeWaypoints())
  }


  @Test
  fun `test part one`() {
    assertEquals(16, partOne(partOneData))
    assertEquals(11, partOne(partOneData2))
    assertEquals(30, partOne(partOneData3))
    assertEquals(35, partOne(partOneData4))
  }

  @Test
  fun `test part two`() {
    assertEquals(32, partTwo(partTwoData))
    assertEquals(33, partTwo(partTwoData2))
    assertEquals(55, partTwo(partTwoData3))
    assertEquals(103, partTwo(partTwoData4))
  }

}