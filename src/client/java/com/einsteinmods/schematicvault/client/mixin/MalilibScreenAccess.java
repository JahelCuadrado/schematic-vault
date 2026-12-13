package com.einsteinmods.schematicvault.client.mixin;

import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Reads the widget list of MaLiLib's {@code GuiBase} (protected, no getter; since MaLiLib 0.31 it
 * also holds the buttons, in the order added): {@code GuiSchematicLoad#createButtons} makes its
 * "Litematica menu" button in a local, and the mod's own buttons are removed from it. The target is
 * named by string and the list's element type stays out, so no MaLiLib type is here. Optional:
 * {@link Pseudo} skips the mixin without MaLiLib; callers check {@code instanceof}, because a mixin
 * that cannot apply only logs. Adds no code to any path of the screen: nothing per frame or tick.
 */
@Pseudo
@Mixin(targets = "fi.dy.masa.malilib.gui.GuiBase")
public interface MalilibScreenAccess {
  @Accessor("widgets")
  List<?> schematicvault$widgets();
}
