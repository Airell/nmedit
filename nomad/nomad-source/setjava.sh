# Use the JDK registered with macOS, else Homebrew's openjdk, else the old Java plug-in
JAVA_HOME=$(/usr/libexec/java_home 2>/dev/null)
for j in /opt/homebrew/opt/openjdk /usr/local/opt/openjdk "/Library/Internet Plug-Ins/JavaAppletPlugin.plugin/Contents/Home"; do
  if [ -z "${JAVA_HOME}" ] && [ -x "$j/bin/java" ]; then
    JAVA_HOME="$j"
  fi
done
export JAVA_HOME
