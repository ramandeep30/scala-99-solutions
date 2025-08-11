package com.solutions

object Remove {

  def removeAt(index: Int, list: List[String]): (List[String], String) = {
    def inner(count: Int, list: List[String], res: List[String]): (List[String], String) = {
      list match {
        case head :: rest if (count + 1) == index => (res ::: rest, head)
        case head :: rest => inner(count + 1, rest, res :+ head)
        case Nil if count != 0 => throw new Exception("Index not found!")
        case Nil => throw new Exception("Empty List!")
      }
    }
    inner(0, list, List.empty[String])
  }

}
