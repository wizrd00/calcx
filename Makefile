OUT = /tmp/out

run:
	javac -d $(OUT) $$(find core -name '*.java')
	java -cp $(OUT) calcx.core.Main

debug:
	javac -g -d $(OUT) $$(find core -name '*.java')
	jdb -classpath $(OUT) calcx.core.Main
