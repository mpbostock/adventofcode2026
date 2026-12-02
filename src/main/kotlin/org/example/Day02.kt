package org.example

object Day02 {
  private const val WAYPOINTS = "roygbv"
  fun partOne(input: List<String>): Int = runProgram(input[0])

  fun partTwo(input: List<String>): Int {
    return runProgram(input[0].rearrangeWaypoints())
  }

  private fun runProgram(program: String): Int =
    ("r$program").zipWithNext().fold(0) { distance, pair -> distance + pair.first.distanceTo(pair.second) }

  fun Char.distanceTo(other: Char): Int {
    if (this == other) {
      return WAYPOINTS.length
    }
    val currentIndex = WAYPOINTS.indexOf(this)
    val otherIndex = WAYPOINTS.indexOf(other)
    if (otherIndex < currentIndex) {
      return otherIndex + WAYPOINTS.length - currentIndex
    }
    return otherIndex - currentIndex
  }

  fun String.rearrangeWaypoints(): String {
    tailrec fun rearrange(start: Char, waypoints: String, acc: List<Char>): String {
      return if (waypoints.isEmpty()) {
        acc.joinToString("")
      } else {
        val furthestWaypoint = waypoints.withIndex().maxBy { start.distanceTo(it.value) }
        rearrange(
          furthestWaypoint.value,
          waypoints.removeRange(furthestWaypoint.index, furthestWaypoint.index + 1),
          acc + furthestWaypoint.value
        )
      }
    }
    return rearrange('r', this, emptyList())
  }

  private val input = FileIO.readInput("day02input.txt") { s -> s }

  @JvmStatic
  fun main(args: Array<String>) {
    val partOneSolution = partOne(input)
    println(partOneSolution)

    val partTwoSolution = partTwo(input)
    println(partTwoSolution)
  }
}