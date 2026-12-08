package org.example

object Day05 {
  sealed interface Button {
    fun press(displayedValue: Int): Int
    val canStartWith: Boolean
  }

  class AppendButton(val value: Int) : Button {
    override fun press(displayedValue: Int): Int = if (displayedValue == 0) {
      value
    } else {
      "$displayedValue$value".toInt()
    }
    override val canStartWith: Boolean = true
  }

  class MultiplyButton(val value: Int) : Button {
    override fun press(displayedValue: Int): Int = displayedValue * value
    override val canStartWith: Boolean = false
  }

  class DivideButton(val value: Int) : Button {
    override fun press(displayedValue: Int): Int = displayedValue / value
    override val canStartWith: Boolean = false
  }

  class ReplaceButton(val oldValue: Int, val newValue: Int) : Button {
    override fun press(displayedValue: Int): Int =
      displayedValue.toString().replace(oldValue.digitToChar(), newValue.digitToChar()).toInt()
    override val canStartWith: Boolean = oldValue == 0
  }

  object OctalButton : Button {
    override fun press(displayedValue: Int): Int = displayedValue.toString(8).toInt()
    override val canStartWith: Boolean = false
  }

  object BackspaceButton : Button {
    override fun press(displayedValue: Int): Int {
      val asString = displayedValue.toString()
      return if (asString.length == 1) 0 else asString.dropLast(1).toInt()
    }
    override val canStartWith: Boolean = false
  }

  class FancyMicrowave(val buttons: List<Button>) {

    fun reachableNumbers(maxButtonsPressed: Int = 99, valueValid: (Int) -> Boolean = { true }): Set<Int> {
      val reachable = mutableSetOf(0)
      for (times in 0..<maxButtonsPressed) {
        val newReachable = mutableSetOf<Int>()
        val possibleButtons = if (times == 0) buttons.filter { it.canStartWith } else buttons
        possibleButtons.forEach { button ->
          reachable.forEach { displayedValue ->
            val newDisplayValue = button.press(displayedValue)
            if (valueValid(newDisplayValue)) {
              newReachable.add(newDisplayValue)
            }
          }
        }
        if (!reachable.addAll(newReachable)) {
          break
        }
      }
      return reachable
    }

    companion object {
      fun fromInput(input: List<String>): FancyMicrowave {
        val buttonTokens = input.first().replace("[", "").replace("]", "").split(" ")
        val buttons = buttonTokens.map { token ->
          when {
            token.length == 1 -> AppendButton(token.first().digitToInt())
            token.startsWith("*") -> MultiplyButton(token.substringAfter("*").toInt())
            token.startsWith("/") -> DivideButton(token.substringAfter("/").toInt())
            token == "oct" -> OctalButton
            token == "bksp" -> BackspaceButton
            else -> ReplaceButton(token.first().digitToInt(), token.last().digitToInt())
          }
        }
        return FancyMicrowave(buttons)
      }
    }
  }

  fun partOne(input: List<String>): Int = FancyMicrowave.fromInput(input).reachableNumbers(maxButtonsPressed = 3).sum()

  fun partTwo(input: List<String>): Int = FancyMicrowave.fromInput(input).reachableNumbers(valueValid = { it <= 9999 }).sum()

  private val input = FileIO.readInput("day05input.txt") { s -> s }

  @JvmStatic
  fun main(args: Array<String>) {
    val partOneSolution = partOne(input)
    println(partOneSolution)

    val partTwoSolution = partTwo(input)
    println(partTwoSolution)
  }
}