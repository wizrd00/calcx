package calcx.core;

import java.util.LinkedHashSet;
import java.util.HashMap;

public class Exp {
	Set<String> variables();
	double evaluate(Map<String, double> vals) throws ExpException;
	String toFullInfix();
}
