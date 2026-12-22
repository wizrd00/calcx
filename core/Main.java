package calcx.core;

import calcx.core.tokenizer.Tokenizer;
import calcx.core.tokenizer.Token;
import calcx.core.tokenizer.InvalidTokenValue;

public class Main {
	public static void main(String[] args)
	{
		try {
			String exp = "1 2 + a b * /";
			Tokenizer tk = new Tokenizer(exp);
			tk.tokenize();
			Token[] tks = tk.getTokens();
			System.out.printf("tokens count : %d\n", tks.length);
		} catch (InvalidTokenValue e) {
			System.out.printf("%s\n", e);
		}
	}
}
