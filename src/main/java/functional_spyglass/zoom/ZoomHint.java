package functional_spyglass.zoom;

import net.minecraft.network.chat.Component;

/**
 * Action-bar copy shown when the spyglass is raised. The argument is a keybind
 * component so the text names whatever attack is bound to, key or mouse button.
 */
public final class ZoomHint {
	public static final String TRANSLATION_KEY = "functional_spyglass.zoom.hint";

	private boolean scoping;

	public boolean startedScoping(boolean scoping) {
		boolean started = scoping && !this.scoping;
		this.scoping = scoping;
		return started;
	}

	public static Component message(String keybindName) {
		return Component.translatable(TRANSLATION_KEY, Component.keybind(keybindName));
	}
}
