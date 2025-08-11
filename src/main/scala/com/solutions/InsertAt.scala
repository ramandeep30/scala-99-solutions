package com.solutions

object InsertAt {

  def insertAt(element: String, index: Int, list: List[String]): List[String] = {
    def inner(count: Int, list: List[String], res: List[String]): List[String] = {
      list match {
        case head :: rest if count == index => ((res :+ element) :+ head) ::: rest
        case head :: rest => inner(count + 1, rest, res :+ head)
        case Nil => res
      }
    }
    inner(0, list, List.empty[String])
  }

  def main(args: Array[String]): Unit = {
    print(s"Check 1: ${insertAt("new", 3, List("a", "b", "c", "d"))}")
  }
}
