package gg.striker.client;

import java.awt.Robot;

/**
 * Sends standard Windows virtual-key media commands.
 * Java's KeyEvent class does not define constants for these media keys,
 * so the documented Win32 virtual-key values are declared locally.
 */
public final class MediaControls {
    private static final int VK_MEDIA_NEXT_TRACK = 0xB0;
    private static final int VK_MEDIA_PREV_TRACK = 0xB1;
    private static final int VK_MEDIA_PLAY_PAUSE = 0xB3;

    private MediaControls() {}

    private static boolean send(int keyCode) {
        try {
            Robot robot = new Robot();
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    public static boolean playPause() { return send(VK_MEDIA_PLAY_PAUSE); }
    public static boolean next() { return send(VK_MEDIA_NEXT_TRACK); }
    public static boolean previous() { return send(VK_MEDIA_PREV_TRACK); }
}
