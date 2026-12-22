package calcx.core.tokenizer;

public class Tokenizer {
	private char[] chrs;

	public Tokenizer(String str)
		throws InvalidTokenValue
	{
		// valid operators are + - * /
		for (int i = 0; i < str.length(); i++) {
			char chr = str.chatAt(i);
			if (
				isOperator(chr) || isLetter(chr) ||
				isDigit(chr) || isSpace(chr)
			)
				chrs[i] = chr;
			else
				throw InvalidTokenValue(
				    String.format(
				    "The character '%c' can't be tokenized",
				    chr
				    )
				);
		}
	}

	public Token[] tokenize(String str)
	{
		for (char c : chrs) {
			
		}
	}

	private boolean isOperator(char c)
	{
		return ((c == '+') || (c == '-') || (c == '*') || (c == '/'));
	}

	private boolean isLetter(char c)
	{
		return ((c >= 'a') && (c <= 'z')) || ((c >= 'A') && (c <= 'Z'));
	}

	private boolean isDigit(char c)
	{
		return Character.isDigit(c);
	}

	private boolean isSpace(char c)
	{
		return (c == ' ');
	}
}
