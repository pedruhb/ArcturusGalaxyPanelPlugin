package com.eu.habbo.galaxyservers.override_packets.incoming;

import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.galaxyservers.override_packets.outgoing.OverrideMarketplaceConfigComposer;

public class OverrideRequestMarketplaceConfigEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        this.client.sendResponse(new OverrideMarketplaceConfigComposer());
    }
}
