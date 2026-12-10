package edu.luc.etl.sigcse13.scala.integration

import Integration.*
import Fixtures.*

/** Checks that each integration strategy approximates the same integral.
  */
class Tests extends munit.FunSuite:

  test("testSequential"):
    assertEqualsDouble(integrateSequential(0, 10, 1000, sqr), 333.3, 0.1)

  test("testParallel"):
    assertEqualsDouble(integrateParallel(0, 10, 1000, sqr), 333.3, 0.1)

  test("testParallelGranular"):
    assertEqualsDouble(integrateParallelGranular(10)(0, 10, 1000, sqr), 333.3, 0.1)

end Tests
