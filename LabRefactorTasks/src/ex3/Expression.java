package ex3;

public class Expression {
	private final Evaluatable expression;

	public Expression(int constant) {
		this.expression = new Constant(constant);
	}

	public Expression(char op, Expression left, Expression right) {
		switch (op) {
			case '+':
				this.expression = new Addition(left, right);
				break;
			case '-':
				this.expression = new Subtraction(left, right);
				break;
			case '*':
				this.expression = new Multiplication(left, right);
				break;
			case '/':
				this.expression = new Division(left, right);
				break;
			default:
				throw new IllegalArgumentException("Unsupported operator: " + op);
		}
	}

	public int evaluate() {
		return expression.evaluate();
	}
}
