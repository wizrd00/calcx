package calcx.core.tokenizer;

import java.util.ArrayList;

public class Tokenizer {
	private ArrayList<Character> chrs;
	private ArrayList<Token> tokens;

	public Tokenizer(String str)
		throws InvalidTokenValue
	{
		chrs = new ArrayList<>();
		tokens = new ArrayList<>();
		// valid operators are + - * /
		for (int i = 0; i < str.length(); i++) {
			char chr = str.charAt(i);
			if (isOperator(chr) || isLetter(chr) || isDigit(chr) ||
			    isSpace(chr) || isParantez(chr))
				chrs.add(chr);
			else
				throw new InvalidTokenValue(
				    String.format(
				    "The character '%c' can't be tokenized",
				    chr
				    )
				);
		}
	}

	public Token[] getTokens()
	{
		Token[] tokens = new Token[this.tokens.size()];
		tokens = this.tokens.toArray(tokens);
		return tokens;
	}

	public void tokenize()
		throws InvalidTokenValue
	{
		String msg = "Cannot merge '%s' + '%c' into one token";
		String buf = "";
		TokenType buf_type = null;
		for (char c : chrs) {
			if (isOperator(c)) {
				if (buf.length() > 0) {
					addNewToken(buf, buf_type);
					buf = "";
					buf_type = null;
				}
				addNewToken(c, TokenType.OPT);
			} else if (isLetter(c)) {
				if (buf.length() > 0) {
					if (buf_type == TokenType.VAR) {
						buf += Character.toString(c);
					} else {
						throw new InvalidTokenValue(
							String.format(
								msg, buf, c
							)
						);
					}
				} else {
					buf = Character.toString(c);
					buf_type = TokenType.VAR;
				}
			} else if (isDigit(c)) {
				if (buf.length() > 0) {
					buf += Character.toString(c);
				} else {
					buf = Character.toString(c);
					buf_type = TokenType.NUM;
				}

			} else if (isSpace(c)) {
				if (buf.length() > 0) {
					addNewToken(buf, buf_type);
					buf = "";
					buf_type = null;
				}
			} else if (isParantez(c)) {
				if (buf.length() > 0) {
					addNewToken(buf, buf_type);
					buf = "";
					buf_type = null;
				}
				addNewToken(c, (c == '(') ? TokenType.OPAR :
				    TokenType.CPAR);
			} else {
				throw new InvalidTokenValue(
					String.format(
						"Untokenizable character %c",
						c
					)
				);
			}
		}
		if (buf.length() > 0)
			addNewToken(buf, buf_type);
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

	private boolean isParantez(char c)
	{
		return (c == '(') || (c == ')');
	}

	private void addNewToken(String token, TokenType type)
	{
		System.out.println(token);
		this.tokens.add(new Token(token, type));
	}

	private void addNewToken(char token, TokenType type)
	{
		System.out.println(Character.toString(token));
		this.tokens.add(new Token(Character.toString(token), type));
	}
}
