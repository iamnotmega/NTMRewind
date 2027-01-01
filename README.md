# NTM Rewind for Minecraft 1.6.4

A backport of HBM's Nuclear Tech Mod for older Minecraft versions

> [!IMPORTANT] 
> NTM Rewind is currently in **very early stages of development.** Expect bugs, crashes and missing content.

# Building from source

1. Make sure you have Java 8 installed on your machine, you can get it from https://adoptium.net.

2. Install [git](https://git-scm.com/downloads) if you haven't already.

3. Open your terminal and navigate to the directory where the source code will be downloaded.
4. Download the source code:
```bash
git clone https://github.com/iamnotmega/NTMRewind.git
```

5. Compile the mod:
```bash
./gradlew build
```

Alternatively, you can run the mod directly in a development environment: 
```bash
./gradlew runClient
```

The compiled mod will be found in `build/libs` as a `.jar` file. To install it, navigate to your `.minecraft` folder (location may vary) and place it into the `mods/` folder. **Make sure to use the JAR that doesn't have the `-srg` suffix!**

# License
NTM Rewind is licensed under the GNU Lesser General Public License Version 3. It uses modified and adapted source code from [the original project](https://github.com/HbmMods/Hbm-s-Nuclear-Tech-GIT). All original code and assets remain attributed to their respective owners. **NTM Rewind is not a fork.** You can find the full license text in the `LICENSE` and `LICENSE.LESSER` files.
