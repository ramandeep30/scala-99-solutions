package com.solutions

object Encode {

  /** *
   * Since Symbol literals are deprecated in Scala 2.13. We are using String instead.
   *
   * @param list
   * @return
   */
  def encode(list: List[String]): List[(Int, String)] = {
    def inner(list: List[String], res: List[(Int, String)], count: Int): List[(Int, String)] = {
      list match {
        case head :: head1 :: rest if head == head1 => inner(head1 :: rest, res, count + 1)
        case head :: head1 :: rest => inner(head1 :: rest, res :+ (count + 1, head), 0)
        case head :: Nil => res :+ (count + 1 , head)
        case Nil => res
      }
    }
    inner(list, List.empty[(Int, String)], 0)
  }

}
