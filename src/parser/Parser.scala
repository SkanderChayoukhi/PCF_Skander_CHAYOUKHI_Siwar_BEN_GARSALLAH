package parser
import ast.Term
import Term.*
import ast.Op.*
import lexer.Token
import lexer.Token.*
import lexer.Lexer.nextToken

object Parser:
  private def expectRPAR(): Unit =
    val token = nextToken()
    if token != RPAR then
      throw new Exception(s"Expected ), got: $token")
  def parse(token: Token): Term =
    token match
      case NUMBER(value) => Number(value)
      case LPAR => parseCompositeTerm(nextToken())
      case _ => throw new Exception(s"Unexpected token: $token")

  def parseCompositeTerm(token2: Token): Term =
    token2 match
      case PLUS =>
        val exp1 = parse(nextToken())
        val exp2 = parse(nextToken())
        val token = nextToken()
        if token == RPAR then
          BinaryTerm(Plus, exp1, exp2)
        else
          throw new Exception(s"Unexpected token: $token")
      case MINUS =>
        val exp1 = parse(nextToken())
        val exp2 = parse(nextToken())
        val token = nextToken()
        if token == RPAR then
          BinaryTerm(Minus, exp1, exp2)
        else
          throw new Exception(s"Unexpected token: $token")
      case MULTIPLY =>
        val exp1 = parse(nextToken())
        val exp2 = parse(nextToken())
        val token = nextToken()
        if token == RPAR then
          BinaryTerm(Times, exp1, exp2)
        else
          throw new Exception(s"Unexpected token: $token")
      case DIVIDE =>
        val exp1 = parse(nextToken())
        val exp2 = parse(nextToken())
        val token = nextToken()
        if token == RPAR then
          BinaryTerm(Div, exp1, exp2)
        else
          throw new Exception(s"Unexpected token: $token")
      case IFZ =>
        val exp1 = parse(nextToken())
        val exp2 = parse(nextToken())
        val exp3 = parse(nextToken())
        val token = nextToken()
        if token == RPAR then
          IfZero(exp1, exp2, exp3)
        else
          throw new Exception(s"Unexpected token: $token")
      case LET =>
        nextToken() match
          case IDENT(name) =>
            val t1 = parse(nextToken())
            nextToken() match
              case IN =>
                val t2 = parse(nextToken())
                expectRPAR()
                Let(name, t1, t2)
              case t => throw new Exception(s"Expected IN, got: $t")
          case t => throw new Exception(s"Expected identifier, got: $t")
      case IDENT(name) => Var(name)
      case _ => throw new Exception(s"Unexpected token: $token2")
      
