
package com.mdtt.client;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TierData {

    private static final Map<UUID, String> PLAYER_TIERS = new HashMap<>();

    public static void setTier(UUID player, String tier) {
        PLAYER_TIERS.put(player, tier);
    }

    public static String getTier(UUID player) {
        return PLAYER_TIERS.getOrDefault(player, "");
    }

    public static void removeTier(UUID player) {
        PLAYER_TIERS.remove(player);
    }

    public static void clear() {
        PLAYER_TIERS.clear();
    }
}
