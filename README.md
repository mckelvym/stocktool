# Stocktool

## About

Eclipse RCP calculator for stock trades: cost per share, gain or loss, and target price, with an Eclipse feature and an update site.

## Context

This repository has three Eclipse projects:

- [`stocktool`](stocktool): the plug-in with the application and the calculator view.
- [`stocktool.feature`](stocktool.feature): the feature "Stocktool Core" for the product export.
- [`stocktool.update`](stocktool.update): an update site for the feature.

## Calculator

![The Stocktool window](doc/stocktool.png)

Select **Buy** or **Sell** at **Market Side**. Then type the values and click **Calculate**. The labels with two names show the buy name first and the sell name second.

For a buy, type the money that you have (**Capital / Basis**), the cost of one share (**Cost Per Share**), the price that you want to sell at (**Target Price**) and the **Trading Fee**. The tool calculates these values:

- **Number of Shares**: (capital − fee) ÷ cost per share.
- **Gain / Loss**: the whole number of shares × target price − (capital − fee).
- **% Change**: the gain or loss as a percentage of capital − fee.

For a sell, type the money that you paid for the shares (**Capital / Basis**), the number of shares (**# Shares**), the **Target Price** and the **Trading Fee**. The tool calculates these values:

- **Purchase Price**: the capital ÷ the number of shares.
- **Gain / Loss**: shares × target price − fee − capital.
- **% Change**: the gain or loss as a percentage of the capital.

An empty field is zero. If the tool must divide by a value that is zero or less, it shows the message "One or more of the fields produced a divide by zero condition."

[`MainController`](stocktool/src/stocktool/controllers/MainController.java) does the calculations. [`MainView`](stocktool/src/stocktool/views/MainView.java) sends the values to the controller in the events of [`events`](stocktool/src/stocktool/events), and the controller sends the results back.

## Run Stocktool on macOS

These steps use macOS on Apple silicon and the latest release of the [Eclipse platform](https://download.eclipse.org/eclipse/downloads/). Step 2 finds the latest release. Step 4 finds the Java version that this release needs.

Before you start, clone this repository. Do all the steps in the same terminal window.

1. Make an empty folder and go to it:

   ```sh
   mkdir stocktool-run
   cd stocktool-run
   ```

2. Find the name of the latest Eclipse release:

   ```sh
   ECLIPSE_BUILD=$(curl -s https://download.eclipse.org/eclipse/downloads/data.json | grep -oE 'R-[0-9.]+-[0-9]{12}' | head -1)
   ECLIPSE_VERSION=$(echo "$ECLIPSE_BUILD" | cut -d- -f2)
   echo "$ECLIPSE_BUILD"
   ```

3. Download the Eclipse platform and extract it:

   ```sh
   curl -L -O "https://download.eclipse.org/eclipse/downloads/drops4/$ECLIPSE_BUILD/eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   tar -xzf "eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   ```

4. Find the Java version that Eclipse needs, and find a JDK for it:

   ```sh
   ECLIPSE="$PWD/Eclipse.app/Contents/Eclipse"
   JAVA_VERSION=$(grep -o 'requiredJavaVersion=[0-9]*' "$ECLIPSE/eclipse.ini" | cut -d= -f2)
   JDK_HOME=$(/usr/libexec/java_home -v "$JAVA_VERSION+")
   JDK_VERSION=$("$JDK_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.specification.version/ {print $2}')
   echo "Eclipse needs Java $JAVA_VERSION. The JDK is version $JDK_VERSION: $JDK_HOME"
   ```

   The JDK version must be equal to or more than the Java version. If it is less, install a JDK of the necessary version, for example from [Amazon Corretto](https://aws.amazon.com/corretto/) or [Eclipse Temurin](https://adoptium.net/temurin/releases/). Then do this step again. If no applicable JDK is installed, `java_home` gives a different JDK and shows no error. If you extracted the JDK from a `.tar.gz` file, set `JDK_HOME` to its `Contents/Home` folder after this step.

5. Set `REPO` to the path of your clone:

   ```sh
   REPO=~/stocktool
   ```
6. Compile the plug-in:

   ```sh
   PLUGIN="$REPO/stocktool"
   ECLIPSE_JARS=$(find "$ECLIPSE/plugins" -name '*.jar' | tr '\n' ':')
   mkdir -p build/classes
   "$JDK_HOME/bin/javac" -nowarn -cp "$ECLIPSE_JARS:$PLUGIN/lib/log4j-1.2.15.jar" -d build/classes $(find "$PLUGIN/src" -name '*.java')
   ```

7. Make the plug-in jar and copy it to the `dropins` folder of Eclipse:

   ```sh
   (cd "$PLUGIN" && cp -R plugin.xml META-INF lib src/log4j.properties "$OLDPWD/build/classes/")
   (cd build/classes && "$JDK_HOME/bin/jar" cfm ../stocktool_1.0.0.jar META-INF/MANIFEST.MF .)
   mkdir -p "$ECLIPSE/dropins"
   cp build/stocktool_1.0.0.jar "$ECLIPSE/dropins/"
   ```

   The files in the jar are the files that `build.properties` of the plug-in names.

8. Start Stocktool:

   ```sh
   Eclipse.app/Contents/MacOS/eclipse -vm "$JDK_HOME/lib/libjli.dylib" -application stocktool.application -product stocktool.Stocktool -data "$PWD/workspace"
   ```

   Use the two options `-application` and `-product`. Without `-application`, Eclipse starts its own workbench.

9. If the window does not come to the front, click **Eclipse** in the Dock.

These steps were tested on macOS 26.7 with Eclipse 4.42 and Temurin JDK 25.0.5.

Known limitations:

- For a buy, the gain or loss uses only the whole number of shares, but it subtracts all of the capital. The money that is not enough for one more share counts as a loss.
- For a buy, the gain or loss does not include a fee for the sale.
- These steps do not use the feature, the product export or the update site.
- The description, copyright and license in `feature.xml` are the placeholder text of the feature template.

## Credits

- The images in [`stocktool/icons`](stocktool/icons) are from the Eclipse RCP application templates, under the Eclipse Public License.
- [log4j](https://logging.apache.org/log4j/1.x/) 1.2.15 in [`stocktool/lib`](stocktool/lib) is from the Apache Software Foundation, under the [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0).
