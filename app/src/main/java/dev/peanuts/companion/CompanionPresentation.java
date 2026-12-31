package dev.peanuts.companion;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;

/** The companion page (CompanionPage) on the second display, owned by the game's activity */
final class CompanionPresentation extends Presentation {
    private final CompanionPage page;

    CompanionPresentation(Context outer, Display display, String gameName) {
        super(outer, display, android.R.style.Theme_DeviceDefault_NoActionBar_Fullscreen);
        page = new CompanionPage(getContext(), getWindow(), gameName);
    }

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        Window w = getWindow();
        w.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
        w.setDecorFitsSystemWindows(false);
        // setAttributes, not just mutating getAttributes(): the mutation alone never reached WindowManager (dumpsys on the
        // Lite+ showed no layoutInDisplayCutoutMode on this window), so the 48px navigation bar on the second display
        // kept its black band at the bottom of every companion (2026-12-23). CompanionScreen.edgeToEdge does it this way.
        WindowManager.LayoutParams a = w.getAttributes();
        a.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS;
        w.setAttributes(a);
        w.addFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);   // the whole screen, under a navigation bar if the display has one (as BottomScreen)
        w.setNavigationBarColor(0);
        w.setStatusBarColor(0);
        dev.peanuts.ui.Themes.apply(getContext());   // the chosen theme: a presentation context starts from the display, else pn_* resolve to magenta
        View root = page.create();
        root.setFitsSystemWindows(false);
        root.setOnApplyWindowInsetsListener((v, in) -> WindowInsets.CONSUMED);   // no inset padding: the page is the full 1280x960
        setContentView(root);
    }

    @Override protected void onStart() { super.onStart(); page.start(); }
    @Override protected void onStop() { page.stop(); super.onStop(); }

    /** show() failed: Android started the dialog before it refused the window, and does not stop it, so its page would go on polling with no window */
    void refused() { page.stop(); }
}
