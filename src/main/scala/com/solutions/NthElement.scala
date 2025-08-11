package com.solutions

object NthElement {

  def nth(n: Int, list: List[Int]): Int = {
    def inner(count: Int, list: List[Int]): Int = {
      list match {
        case head :: _ if count == n => head
        case _ :: rest => inner(count + 1, rest)
        case Nil if count == 0 => throw new Exception("Empty List")
        case Nil if count != 0 => throw new Exception("Not enough elements")
      }
    }
    inner(0, list)
  }
}
