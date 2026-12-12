import scala.io.Source
import scala.collection.mutable

object Main extends App {
  val base = "roygbv".toList

  def part1(instructions: List[String]): Int = {
    var distance = 0
    var pointer = 0

    instructions.foreach(instruction => {
      var multiplier = 0
      val startPointer = pointer
      while((pointer != base.indexOf(instruction.charAt(0)) || (startPointer == pointer && multiplier == 0))) {
        pointer += 1
        if (pointer > base.length) {
          pointer = 0
          multiplier += 1
        }
      }
      val incr = multiplier * base.length + pointer - startPointer
      distance += incr
    })
    
    distance
  }

  def part2(instructions: List[String]): Int = {
    // pick instruction that would take us the furthest
    // so, between each pass, sort the instructions according to distance from current position
    var distance = 0

    def calcDistance(startPointer: Int, instruction: Char): (Int, Int) = {
      // return (distance, newPointer)
      var multiplier = 0
      var pointer = startPointer
      while((pointer != base.indexOf(instruction) || (startPointer == pointer && multiplier == 0))) {
        pointer += 1
        if (pointer > base.length) {
          pointer = 0
          multiplier += 1
        }
      }
      (multiplier * base.length + pointer - startPointer, pointer)
    }

    var globalPointer = 0
    var remaining = instructions
    while (remaining.nonEmpty) {
      val sorted = remaining.sortBy(instruction => -calcDistance(globalPointer, instruction.charAt(0))._1)

      val (movedDist, newPointer) = calcDistance(globalPointer, sorted.head.charAt(0))
      distance += movedDist
      globalPointer = newPointer

      remaining = sorted.tail
    }

    distance
  }

  val instructions = Source.fromFile("input.txt").getLines().toList.head.split("").toList

  println("part1")
  println(part1(instructions))
  println("----")
  println("part2")
  println(part2(instructions))
}