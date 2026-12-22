OUT = /tmp/out

run:
	javac -d $(OUT) $$(find src -name '*.java')
	java -cp $(OUT) calcx.core.Main
