package com.solutions

object Pack {
  /** *
   * Since Symbol literals are deprecated in Scala 2.13. We are using String instead.
   *
   * @param list
   * @return
   */
  def pack(list: List[String]): List[List[String]] = {
    def inner(list: List[String], mid: List[String], res: List[List[String]], char: String): List[List[String]] = {
      list match {
        case head :: rest if head == char => inner(rest, mid :+ head, res, char)
        case head :: rest => inner(rest, List(head), res :+ (mid :+ char), head)
        case Nil => res :+ mid
      }
    }
    inner(list, List.empty[String], List.empty[List[String]], list.head)
  }

}
