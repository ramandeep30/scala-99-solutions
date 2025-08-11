package com.solutions

object Penultimate {

  def penultimate(list: List[Int]): Int = {
    list match {
      case secondLast :: _ :: Nil => secondLast
      case _ :: Nil => throw new Exception(s"Only one element in the given list!")
      case _ :: rest => penultimate(rest)
      case Nil => throw new Exception(s"Empty list!")
    }
  }
}
