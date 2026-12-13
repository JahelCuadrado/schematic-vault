package com.einsteinmods.schematicvault.client.cache;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;

/**
 * A thumbnail on the GPU, sampled linearly: list rows draw the 96 px picture at about a fifth of
 * its size, where vanilla's nearest sampling ({@code TextureResources#from2dImage}) would drop most
 * pixels. Registered the way vanilla registers its own images ({@code FaviconTexture#upload}): an
 * {@link ExternalTextureProvider} frees nothing, so the owner frees it with {@link #release}.
 */
final class ThumbnailTexture {
  private ThumbnailTexture() {}

  /** Uploads {@code image} (closing it) and registers it under {@code texture}. */
  static TextureResources upload(TextureManager textures, Identifier texture, NativeImage image) {
    try (image) {
      TextureResources resources =
          TextureResources.from2dImage(
              texture::toString,
              image,
              RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
      textures.registerProvider(texture, new ExternalTextureProvider(resources));
      return resources;
    }
  }

  /** Unregisters {@code texture} and frees its GPU memory. */
  static void release(TextureManager textures, Identifier texture, TextureResources resources) {
    textures.release(texture);
    resources.close();
  }
}
