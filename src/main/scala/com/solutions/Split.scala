package com.solutions

object Split {

  def split(n: Int, list: List[String]): (List[String], List[String]) = {
    def inner(count: Int, list: List[String], res: List[String]): (List[String], List[String]) = {
      list match {
        case head :: rest if count < n => inner(count + 1, rest, res :+ head)
        case _ :: rest => (res, rest)
        case Nil if count != 0 => (res, List.empty[String])
        case Nil => (List.empty[String], List.empty[String])
      }
    }
    inner(0, list, List.empty[String])
  }

}
