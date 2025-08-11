package com.solutions

object Reverse {

  def reverse(list: List[Int]): List[Int] = {
    list.foldLeft(List.empty[Int])((a,b) => b +: a)
  }
}
