package functional_spyglass.zoom;

import functional_spyglass.MinecraftTestBootstrap;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.KeybindContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ZoomHintTest {

	@Test
	void hintShowsOnlyWhenTheGlassIsRaised() {
		ZoomHint hint = new ZoomHint();
		assertFalse(hint.startedScoping(false));
		assertTrue(hint.startedScoping(true));
		assertFalse(hint.startedScoping(true));
		assertFalse(hint.startedScoping(false));
		assertTrue(hint.startedScoping(true));
	}

	@Test
	void messageNamesTheBoundControl() {
		MinecraftTestBootstrap.init();
		Component message = ZoomHint.message("key.attack");
		TranslatableContents contents = assertInstanceOf(TranslatableContents.class, message.getContents());
		assertEquals(ZoomHint.TRANSLATION_KEY, contents.getKey());
		assertEquals(1, contents.getArgs().length);
		Component control = assertInstanceOf(Component.class, contents.getArgs()[0]);
		KeybindContents keybind = assertInstanceOf(KeybindContents.class, control.getContents());
		assertEquals("key.attack", keybind.getName());
	}

	@Test
	void englishCopyLeavesRoomForTheControlName() throws Exception {
		try (InputStream in = ZoomHint.class.getClassLoader()
				.getResourceAsStream("assets/functional_spyglass/lang/en_us.json")) {
			assertNotNull(in);
			String json = new String(in.readAllBytes(), StandardCharsets.UTF_8);
			assertTrue(json.contains("\"functional_spyglass.zoom.hint\""));
			assertTrue(json.contains("Press %s to change zoom"));
		}
	}
}
