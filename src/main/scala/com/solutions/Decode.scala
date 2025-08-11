package com.solutions

object Decode {

  def decode(list: List[(Int, String)]): List[String] = {
    def inner(list: List[(Int, String)], res: List[String], count: Int): List[String] = {
      list match {
        case head :: rest if count < head._1 => inner(head :: rest, res :+ head._2, count + 1)
        case _ :: rest => inner(rest, res, 0)
        case Nil => res
      }
    }
    inner(list, List.empty[String], 0)
  }

}
