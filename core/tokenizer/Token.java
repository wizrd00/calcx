package calcx.core.tokenizer;

public class Token {
	private TokenType type;
	private TokenValue value;

	public Token(String token, TokenType type)
	{
		this.value = new TokenValue(token);
		this.type = type;
	}
}
