package org.example

object Day04 {
  fun smallestNumInstructions(barcode: String): Int {
    val n = barcode.length
    for (length in 1..n) {
      val pattern = arrayOfNulls<Char>(length)
      var valid = true
      for (index in barcode.indices) {
        val color = barcode[index]
        if (color == '?') {
          continue
        }
        val patternIndex = index % length
        val existingColor = pattern[patternIndex]
        if (existingColor != null && existingColor != color) {
          valid = false
          break
        }
        pattern[patternIndex] = color
      }
      if (valid) {
        return length
      }
    }
    return n
  }

  fun partOne(input: List<String>): Int = input.sumOf { smallestNumInstructions(it) }

  fun partTwo(input: List<String>): Int = smallestNumInstructions(input.joinToString(separator = ""))

  private val input = FileIO.readInput("day04input.txt") { s -> s }

  @JvmStatic
  fun main(args: Array<String>) {
    val partOneSolution = partOne(input)
    println(partOneSolution)

    val partTwoSolution = partTwo(input)
    println(partTwoSolution)
  }
}