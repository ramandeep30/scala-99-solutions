package com.solutions

object Drop {

  def drop(n: Int, list: List[String]): List[String] = {
    def inner(count: Int, list: List[String], res: List[String]): List[String] = {
      list match {
        case head :: rest if count == n => inner(1, rest, res)
        case head :: rest => inner(count + 1, rest, res :+ head)
        case Nil => res
      }
    }
    inner(1, list, List.empty[String])
  }

}
