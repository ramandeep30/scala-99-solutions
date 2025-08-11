package com.solutions

object Duplicate {

  def duplicate(list: List[String]): List[String] = {
    def inner(list: List[String], res: List[String]): List[String] = {
      list match {
        case head :: rest => inner(rest, res :+ head :+ head)
        case Nil => res
      }
    }
    inner(list, List.empty[String])
  }

}
