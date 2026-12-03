package org.example

object Day03 {

  class Forest(grid: Grid<Char>) : Grid<Char> by grid {
    private val trees = coordinatesOfInterest

    fun numSquares(): Int =
      generateSquares(trees) { tree, length ->
        val square = Square(tree, length)
        if (trees.contains(square)) setOf(square) else emptySet()
      }.size

    fun numSquaresIncludingRotated(): Int =
      generateSquares(coordinates) { tree, length ->
        Square(
          tree,
          length
        ).allRotations { square -> trees.contains(square) }
      }.size

    fun generateSquares(coords: Set<Coordinate>, squaresCreator: (Coordinate, Int) -> Set<Square>): Set<Square> {
      tailrec fun genSquares(coords: Set<Coordinate>, acc: Set<Square>): Set<Square> = if (coords.isEmpty()) {
        acc
      } else {
        val currentCoord = coords.first()
        genSquares(
          coords - currentCoord,
          acc + (1..width).filter { length -> currentCoord.x + length < width && currentCoord.y + length < height }
            .flatMap { length -> squaresCreator(currentCoord, length) }
        )
      }
      return genSquares(coords, emptySet())
    }

    companion object {
      fun fromInput(input: List<String>): Forest = Forest(Grid.fromInput(input, '.', { c -> c }) { c, _ -> c == '#' })
    }
  }

  fun partOne(input: List<String>): Int = Forest.fromInput(input).numSquares()

  fun partTwo(input: List<String>): Int = Forest.fromInput(input).numSquaresIncludingRotated()

  private val input = FileIO.readInput("day03input.txt") { s -> s }

  @JvmStatic
  fun main(args: Array<String>) {
    val partOneSolution = partOne(input)
    println(partOneSolution)

    val partTwoSolution = partTwo(input)
    println(partTwoSolution)
  }
}