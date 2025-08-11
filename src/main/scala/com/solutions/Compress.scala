package com.solutions

object Compress {
  /***
   * Since Symbol literals are deprecated in Scala 2.13. We are using String instead.
   * @param list
   * @return
   */
  def compress(list: List[String]): List[String] = {
    def inner(list: List[String], res: List[String], element: String): List[String] = {
      list match {
        case head :: rest if head == element => inner(rest, res, element)
        case head :: rest => inner(rest, res :+ element, head)
        case Nil => res :+ element
      }
    }
    inner(list, List.empty[String], list.head)
  }
}
