package com.solutions

object Length {

  def length(list: List[Int]): Int  = {
    list.fold(0)((size, iter) => size + 1)
  }
}
