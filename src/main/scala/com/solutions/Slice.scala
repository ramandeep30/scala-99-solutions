package com.solutions

object Slice {

  def slice(i: Int, k: Int, list: List[String]): List[String] = {
    def inner(count: Int, list: List[String], res: List[String]): List[String] = {
      list match {
        case head :: rest if count >= i && count < k => inner(count + 1, rest, res :+ head)
        case head :: rest => inner(count + 1, rest, res)
        case Nil => res
      }
    }
    inner(0, list, List.empty[String])
  }

}
