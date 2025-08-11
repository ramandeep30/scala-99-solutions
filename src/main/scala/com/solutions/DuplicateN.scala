package com.solutions

object DuplicateN {

  def duplicateN(n: Int, list: List[String]): List[String] = {
    def inner(count: Int, list: List[String], res: List[String]): List[String] = {
      list match {
        case head :: rest if count < n => inner(count + 1, head :: rest, res :+ head)
        case _ :: rest => inner(0, rest, res)
        case Nil => res
      }
    }
    inner(0, list, List.empty[String])
  }

}
