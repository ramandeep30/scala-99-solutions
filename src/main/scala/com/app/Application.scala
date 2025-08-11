package com.app

import com.solutions._

object Application extends App {

  print(s"\n\n ************ SCALA_99 QUESTIONS ************ \n")
  print(s"\n1.  Last element of a list [1, 1, 2, 3, 5, 8]: ${LastElement.last(List(1, 1, 2, 3, 5, 8))}")
  print(s"\n2.  Last but one element of a list [1, 1, 2, 3, 5, 8]: ${Penultimate.penultimate(List(1, 1, 2, 3, 5, 8))}")
  print(s"\n3.  Kth element of a list [2, List(1, 1, 2, 3, 5, 8]: ${NthElement.nth(2, List(1, 1, 2, 3, 5, 8))}")
  print(s"\n4.  The number of elements of a list [1, 1, 2, 3, 5, 8]: ${Length.length(List(1, 1, 2, 3, 5, 8))}")
  print(s"\n5.  Reverse of a list [1, 1, 2, 3, 5, 8]: ${Reverse.reverse(List(1, 1, 2, 3, 5, 8))}")
  print(s"\n6.  whether a list is a palindrome [1, 2, 3, 2, 1)]: ${Palindrome.palindrome(List(1, 2, 3, 2, 1))}")
  print(s"\n7.  Flatten a nested list structure [List(List(1, 1), 2, List(3, List(5, 8)))]: ${Flatten.flatten(List(List(1, 1), 2, List(3, List(5, 8))))}")
  print(s"\n8.  Eliminate consecutive duplicates of list elements [a, a, a, a, b, c, c, a, a, d, e, e, e, e]: ${Duplicate.duplicate(List("a", "a", "a", "a", "b", "c", "c", "a", "a", "d", "e", "e", "e", "e"))}")
  print(s"\n9.  Pack consecutive duplicates of list elements into sublists [a, a, a, a, b, c, c, a, a, d, e, e, e, e]: ${Pack.pack(List("a", "a", "a", "a", "b", "c", "c", "a", "a", "d", "e", "e", "e", "e"))}")
  print(s"\n10. Run-length encoding of a list [a, a, a, a, b, c, c, a, a, d, e, e, e, e]: ${Encode.encode(List("a", "a", "a", "a", "b", "c", "c", "a", "a", "d", "e", "e", "e", "e"))}")
  print(s"\n11. Decode a run-length encoded list [List((4, 'a), (1, 'b), (2, 'c), (2, 'a), (1, 'd), (4, 'e))]: ${Decode.decode(List((4, "a"), (1, "b"), (2, "c"), (2, "a"), (1, "d"), (4, "e")))}")
  print(s"\n12. Duplicate the elements of a list [a, b, c, c, d]: ${Duplicate.duplicate(List("a", "b", "c", "c", "d"))}")
  print(s"\n13. Duplicate the elements of a list a given number of times [a, b, c, c, d]: ${DuplicateN.duplicateN(3, List("a", "b", "c", "c", "d"))}")
  print(s"\n14. Drop every Nth element from a list [3, (a, b, c, d, e, f, g, h, i, j, k)]: ${Drop.drop(3, List("a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k"))}")
  print(s"\n15. Split a list into two parts [3, List(a, b, c, d, e, f, g, h, i, j, k)]: ${Split.split(3, List("a", "b", "c", "c", "d", "e", "f", "g", "h", "i", "j", "k"))}")
  print(s"\n16. Extract a slice from a list [3, 7, List(a, b, c, d, e, f, g, h, i, j, k)]: ${Slice.slice(3, 7, List("a", "b", "c", "c", "d", "e", "f", "g", "h", "i", "j", "k"))}")
  print(s"\n17. Rotate a list N places to the left [3, List(a, b, c, d, e, f, g, h, i, j, k)]: ${Rotate.rotate(3, List("a", "b", "c", "c", "d", "e", "f", "g", "h", "i", "j", "k"))}")
  print(s"\n18. Remove the Kth element from a list [1, (a, b, c, d)]: ${Remove.removeAt(1, List("a", "b", "c", "d"))}")
  print(s"\n19. Insert an element at a given position into a list [new, 1, List(a, b, c, d)]: ${InsertAt.insertAt("new", 1, List("a", "b", "c", "d"))}")
  print(s"\n20. Create a list containing all integers within a given range [4,7]: ${Range.range(4, 7)}")

  print(s"\n\n\n *********************************** \n")
}
