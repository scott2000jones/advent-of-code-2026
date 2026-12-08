import scala.io.Source
import scala.collection.mutable

object Main extends App {
  val lines: List[String] = Source.fromFile("input.txt").getLines().toList
  

  val counts = mutable.HashMap.empty[String, Int]

  lines.foreach(line => counts(line) = counts.getOrElse(line, 0) + 1 )

  // counts.foreach{ case (line, count) => println(line + " -> " + count) }

  println("part1")
  println(counts
    .toSeq
    .sortBy { case (_, count) => -count } // reverse, top is at the start
    .take(3)
    .map { case (line, _) => line.toLong }
    .product)
  println("--------")
  println("part2")
  println(counts
    .toSeq
    .sortBy { case (_, count) => count }
    .take(3)
    .map { case (line, _) => line.toLong }
    .product)
}
