package org.AquaMail.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/**
 * Central configuration loader.
 * Precedence: Java system property (-D) -> Environment variable -> config.local.properties -> data.properties -> default.
 */
public class ConfigLoader {

	private static final Properties LOCAL_PROPS = new Properties();
	private static final Properties DEFAULT_PROPS = new Properties();
	private static boolean initialized = false;

	private static synchronized void init() {
		if (initialized) {
			return;
		}
		loadIfExists(Paths.get(System.getProperty("user.dir"), "config.local.properties"), LOCAL_PROPS);
		loadIfExists(Paths.get(System.getProperty("user.dir"), "src", "main", "java", "org", "AquaMail", "resorces", "data.properties"), DEFAULT_PROPS);
		initialized = true;
	}

	private static void loadIfExists(Path path, Properties target) {
		File file = path.toFile();
		if (file.isFile()) {
			try (FileInputStream fis = new FileInputStream(file)) {
				target.load(fis);
			} catch (IOException e) {
				throw new IllegalStateException("Failed to load properties file: " + path, e);
			}
		}
	}

	public static String get(String key) {
		return get(key, null);
	}

	public static String get(String key, String defaultValue) {
		init();
		String sysVal = System.getProperty(key);
		if (sysVal != null && !sysVal.isBlank()) {
			return sysVal.trim();
		}

		String envKey = toEnvKey(key);
		String envVal = System.getenv(envKey);
		if (envVal != null && !envVal.isBlank()) {
			return envVal.trim();
		}
		String prefixedEnvVal = System.getenv("AQUAMAIL_" + envKey);
		if (prefixedEnvVal != null && !prefixedEnvVal.isBlank()) {
			return prefixedEnvVal.trim();
		}

		String localVal = LOCAL_PROPS.getProperty(key);
		if (localVal != null && !localVal.isBlank()) {
			return localVal.trim();
		}

		String defVal = DEFAULT_PROPS.getProperty(key);
		if (defVal != null && !defVal.isBlank()) {
			return defVal.trim();
		}

		return defaultValue;
	}

	public static String getRequired(String key) {
		String val = get(key);
		if (val == null || val.isBlank()) {
			throw new IllegalStateException(
					"Missing required configuration '" + key + "'. Supply via -D" + key + "=..., environment variable AQUAMAIL_"
							+ toEnvKey(key) + ", or config.local.properties.");
		}
		return val;
	}

	public static int getInt(String key, int defaultValue) {
		String val = get(key);
		if (val == null) {
			return defaultValue;
		}
		return Integer.parseInt(val);
	}

	public static boolean getBoolean(String key, boolean defaultValue) {
		String val = get(key);
		if (val == null) {
			return defaultValue;
		}
		return Boolean.parseBoolean(val);
	}

	/**
	 * Resolves the APK path from appUrl (downloading if needed) or appPath.
	 * Returns null if neither is configured and useInstalledApp=true (so Appium launches appPackage/appActivity directly).
	 */
	public static String resolveAppPath() {
		String appUrl = get("appUrl");
		if (appUrl != null) {
			Path downloadDir = Paths.get(System.getProperty("user.dir"), "target", "downloaded-app");
			Path targetApk = downloadDir.resolve("aquamail-latest.apk");
			boolean forceDownload = getBoolean("appDownloadForce", false);
			if (forceDownload || !Files.exists(targetApk)) {
				try {
					Files.createDirectories(downloadDir);
					try (InputStream in = URI.create(appUrl).toURL().openStream()) {
						Files.copy(in, targetApk, StandardCopyOption.REPLACE_EXISTING);
					}
				} catch (IOException e) {
					throw new IllegalStateException("Failed to download APK from appUrl=" + appUrl, e);
				}
			}
			return targetApk.toAbsolutePath().toString();
		}

		if (getBoolean("useInstalledApp", false)) {
			return null;
		}

		String configuredPath = get("appPath");
		if (configuredPath != null) {
			Path p = Paths.get(configuredPath);
			if (!p.isAbsolute()) {
				p = Paths.get(System.getProperty("user.dir")).resolve(p).normalize();
			}
			if (!Files.exists(p)) {
				throw new IllegalStateException("Configured appPath does not exist: " + p);
			}
			return p.toAbsolutePath().toString();
		}

		Path legacyApk = Paths.get(System.getProperty("user.dir"), "src", "test", "java", "org", "AquaMail", "resources",
				"AquaMail-market-1.49.0-399-stable-97a064568.apk");
		if (Files.exists(legacyApk)) {
			return legacyApk.toAbsolutePath().toString();
		}

		return null;
	}

	private static String toEnvKey(String key) {
		return key.replace('.', '_').replace('-', '_').toUpperCase();
	}
}
