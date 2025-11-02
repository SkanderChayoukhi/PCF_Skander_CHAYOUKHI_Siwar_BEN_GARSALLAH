package evaluator

import ast.Term
import ast.Term.*
import ast.Op
import ast.Op.*

object Evaluator :
  def eval(exp: Term): Int = exp match
    case Number(value) => value
    case  IfZero(cond, zBranch, nzBranch) =>
      if eval(cond) == 0 then eval(zBranch) else eval(nzBranch)
    case BinaryTerm(op, exp1, exp2) =>
      val v1 = eval(exp1)
      val v2 = eval(exp2)
      op match
        case Plus  => v1 + v2
        case Minus => v1 - v2
        case Times => v1 * v2
        case Div   => v1 / v2

    

