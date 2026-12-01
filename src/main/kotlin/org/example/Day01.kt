package org.example

object Day01 {
  fun partOne(input: List<String>): Int {
    return input.groupBy { it }
      .entries.sortedByDescending { it.value.size }
      .take(3).map { it.key.toInt() }
      .reduce { acc, i -> acc * i }
  }

  fun partTwo(input: List<String>): Int {
    return input.groupBy { it }
      .entries.sortedBy { it.value.size }
      .take(3).map { it.key.toInt() }
      .reduce { acc, i -> acc * i }
  }

  private val input = FileIO.readInput("day01input.txt") { s -> s }

  @JvmStatic
  fun main(args: Array<String>) {
    val partOneSolution = partOne(input)
    println(partOneSolution)

    val partTwoSolution = partTwo(input)
    println(partTwoSolution)
  }
}