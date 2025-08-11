package com.solutions

object Flatten {

  def flatten(list: List[Any]): List[Int] = {
    list flatMap {
      case l: List[_] => flatten(l)
      case el: Int => List(el)
    }
  }

}
