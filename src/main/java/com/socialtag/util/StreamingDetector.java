package com.socialtag.util;

import java.util.Set;

public class StreamingDetector {
	private static final Set<String> STREAMING_APPS = Set.of(
		"obs64", "obs32", "obs",
		"streamlabs",
		"xsplit",
		"wirecast",
		"nvidia broadcast",
		"restream",
		"ffmpeg",
		"vlc"
	);

	private static long lastCheckTime = 0;
	private static boolean lastResult = false;
	private static final long CHECK_INTERVAL = 1000;

	public static boolean isStreaming() {
		long now = System.currentTimeMillis();
		if (now - lastCheckTime < CHECK_INTERVAL) {
			return lastResult;
		}

		lastCheckTime = now;
		lastResult = checkProcessList();
		return lastResult;
	}

	private static boolean checkProcessList() {
		try {
			String osName = System.getProperty("os.name").toLowerCase();
			ProcessBuilder pb;

			if (osName.contains("win")) {
				pb = new ProcessBuilder("tasklist");
			} else if (osName.contains("mac")) {
				pb = new ProcessBuilder("ps", "aux");
			} else {
				pb = new ProcessBuilder("ps", "aux");
			}

			Process process = pb.start();
			byte[] output = process.getInputStream().readAllBytes();
			process.waitFor();

			String outputStr = new String(output).toLowerCase();

			for (String app : STREAMING_APPS) {
				if (outputStr.contains(app.toLowerCase())) {
					return true;
				}
			}

			return false;
		} catch (Exception e) {
			return false;
		}
	}
}
