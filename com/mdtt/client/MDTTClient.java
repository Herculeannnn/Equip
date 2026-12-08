
package com.mdtt.client;

import net.fabricmc.api.ClientModInitializer;

public class MDTTClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        System.out.println("[MDTT] Maldives TierTagger initialized!");
    }
}

}