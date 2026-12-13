import scala.io.Source

object Main extends App {
  val grid: Vector[String] = Source.fromFile("input.txt").getLines().toVector

  val h = grid.length
  val w = grid.head.length

  var count = 0

  // compute every square (with every side length) and see if all 4 corners are '#'
  for (r <- 0 until h; c <- 0 until w) {
    for (s <- 1 to math.min(h-1-r, w-1-c)) {
      if ((grid(r)(c)) == '#' && (grid(r)(c+s)) == '#' && (grid(r+s)(c)) == '#' && (grid(r+s)(c+s)) == '#') {
        count += 1
      }
    }
  }

  println("part1") 
  println(count) 
  println("----")

  count = 0

  val trees =
  for {
    r <- grid.indices
    c <- grid(r).indices
    if grid(r)(c) == '#'
  } yield (r, c)

  val treeSet = trees.toSet

  for (i <- trees.indices; j <- (i+1) until trees.length) {
    val (r1, c1) = trees(i)
    val (r2, c2) = trees(j)

    val dr = r2 - r1
    val dc = c2 - c1

    val turns = List((-dc, dr), (dc, -dr))

    for ((tr, tc) <- turns) {
      val corner1 = (r2 + tr, c2 + tc)   // next corner after B
      val corner2 = (r1 + tr, c1 + tc)   // next corner after A

      if (treeSet(corner1) && treeSet(corner2)) count += 1
    }
  }

  println(count/4)
}