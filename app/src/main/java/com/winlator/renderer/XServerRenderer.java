package com.winlator.renderer;

import com.winlator.widget.FrameRating;
import com.winlator.widget.XServerRendererView;
import com.winlator.xserver.ScreenInfo;

/**
 * Shared surface used by the X server and call sites that don't care whether
 * the compositor is the Vulkan-backed {@link VulkanRenderer} or the legacy
 * OpenGL {@link GLRenderer} (only kept alive for the VirGL passthrough path).
 */
public interface XServerRenderer {
    boolean isFullscreen();

    /**
     * S23 fork: how the picture is scaled onto the surface, as {@link VulkanRenderer#SCALE_FIT},
     * {@link VulkanRenderer#SCALE_STRETCH} or {@link VulkanRenderer#SCALE_FILL}. The touchpad needs
     * it so touches land where the stretched or cropped picture shows them.
     */
    default int getOutputScalingMode() { return VulkanRenderer.SCALE_FIT; }

    /**
     * S23 fork: the game screen size the picture is scaled from right now, or null if unknown.
     * The touchpad maps from the same size, so the two can't disagree after a resolution change.
     */
    default ScreenInfo getDisplayedScreen() { return null; }

    void setCursorVisible(boolean visible);
    String getForceFullscreenWMClass();
    void setForceFullscreenWMClass(String wmClass);
    void setUnviewableWMClasses(String... classes);
    void setOnFrameRenderedListener(Runnable r);
    void setFrameRating(FrameRating fr);
    XServerRendererView getRendererView();
}
