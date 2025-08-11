package com.solutions

object LastElement {

  def last(list: List[Int]): Int = {
    list.fold(-1)((_,iter) => iter)
  }

}
