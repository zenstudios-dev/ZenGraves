package com.zenstudios.zengraves;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.zenstudios.zenlib.api.ZenLibApi;
import com.zenstudios.zenlib.api.ZenVersion;
import org.junit.jupiter.api.Test;

final class ZenGravesPluginTest {

  @Test
  void acceptsCompatibleZenLibApi() {
    ZenLibApi api = mock(ZenLibApi.class);
    when(api.isApiCompatible(ZenGravesPlugin.MINIMUM_ZENLIB_VERSION)).thenReturn(true);

    assertTrue(ZenGravesPlugin.verifyZenLib(api).isPresent());
  }

  @Test
  void rejectsMissingOrIncompatibleZenLibApi() {
    assertTrue(ZenGravesPlugin.verifyZenLib(null).isEmpty());

    ZenLibApi incompatible = mock(ZenLibApi.class);
    when(incompatible.apiVersion()).thenReturn(ZenVersion.parse("0.2.0"));
    when(incompatible.isApiCompatible(ZenGravesPlugin.MINIMUM_ZENLIB_VERSION)).thenReturn(false);

    assertTrue(ZenGravesPlugin.verifyZenLib(incompatible).isEmpty());
  }
}
