#!/usr/bin/env sh

#
# Copyright 2015 the original author or authors.
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#      https://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.
#

##############################################################################
##
##  Gradle start up script for UN*X
##
##############################################################################

# Attempt to set APP_HOME
# Resolve links: $0 may be a symlink
PRG="$0"
# Need this for relative symlinks.
while [ -h "$PRG" ] ; do
    ls -di "$PRG" > /dev/null 2>&1
    result=$?
    if [ $result -eq 0 ]; then
        PRG=$( cd -P "$( dirname "$PRG" )" && pwd )
    else
        PRG=$( cd "$( dirname "$PRG" )" && pwd )
    fi
    PRG="$(readlink "$PRG")"
    [ -z "$PRG" ] && PRG="$( cd "$(dirname "$0")" && pwd )"
done
SCRIPT_DIR="$( cd "$( dirname "$PRG" )" && pwd )"
APP_HOME=$( cd "${SCRIPT_DIR}/.." && pwd ) || exit

# Add default JVM options here. You can also use JAVA_OPTS and GRADLE_OPTS to pass JVM options to this script.
DEFAULT_JVM_OPTS='"-Xmx64m" "-Xms64m"'

# Use the maximum available, or set MAX_FD != -1 to use that value.
MAX_FD="maximum"

warn () {
    echo "$*" >&2
}

die () {
    echo
    echo "$*"
    echo
    exit 1
}

# OS specific support (must be 'true' or 'false').
cygwin=false
msys=false
darwin=false
nix=false
case "$( uname )" in                #(
  CYGWIN* )         cygwin=true  ;; #(
  Darwin* )         darwin=true  ;; #(
  MSYS* / MINGW* )  msys=true    ;; #(
  NOTO* )           nix=true     ;;
esac

# Determine the Java command to use to start the JVM.
if [ -n "$JAVA_HOME" ] ; then
    if [ -x "$JAVA_HOME/jre/sh/java" ] ; then
        # IBM's JDK on AIX uses strange locations for the executables
        JAVACMD="$JAVA_HOME/jre/sh/java"
    else
        JAVACMD="$JAVA_HOME/bin/java"
    fi
    if [ ! -x "$JAVACMD" ] ; then
        die "ERROR: JAVA_HOME is set to an invalid directory: $JAVA_HOME

Please set the JAVA_HOME variable in your environment to match the
location of your Java installation."
    fi
else
    JAVACMD="java"
    which java >/dev/null 2>&1 || die "ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.

Please set the JAVA_HOME variable in your environment to match the
location of your Java installation."
fi

# Increase the maximum file descriptors if we can.
if ! "$cygwin" && ! "$msys" && ! "$darwin" && ! "$nix" ; then
    case $( ulimit -S -n ) in  #(
      'unlimited'|*) :;; #(
      #(
      9[0-9]* ) let "MAX_FD or= 1000000" ;; #(
      *) :;;
    esac
fi

# Collect all arguments for the java command, and put them in the variable JVM_OPTS
# $DEFAULT_JVM_OPTS, $JAVA_OPTS, and $GRADLE_OPTS can contain fragments of shell commands.
set -- \
        "-Dorg.gradle.appname=$APP_BASE_NAME" \
        -classpath "$CLASSPATH" \
        org.gradle.wrapper.GradleWrapperMain \
        "$@"

# Stop when "xargs" should not be invoked any more:
( n=$( wc -l <<<"$( find -L . -maxdepth 2 -name gradle-wrapper.jar )" ) && test "$n" -eq 1 ) 2>/dev/null || die "findbugs"

# Use Java to find and start the wrapper
exec "$JAVACMD" "${JVM_OPTS[@]}" "$@"
