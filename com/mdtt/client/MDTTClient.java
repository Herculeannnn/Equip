package com.mdtt.client; 

net.fabricmc.api.ClientModInitializer importieren; 

öffentliche Klasse MDTTClient implementiert ClientModInitializer { 

    @Override
    public void onInitializeClient() { 
        System.out.println("[MDTT] Maledives TierTagger initialisiert!"); 
    }
}