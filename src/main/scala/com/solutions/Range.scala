package com.solutions

object Range {

  def range(i: Int, j: Int): List[Int] = {
    def inner(res: List[Int]): List[Int] = {
     val y = for (itr <- i to j)
        yield res :+ itr
      y.flatten.toList
    }
    inner(List.empty[Int])
  }

}
