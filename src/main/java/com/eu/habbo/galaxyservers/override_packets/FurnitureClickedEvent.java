package com.eu.habbo.galaxyservers.override_packets;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.wired.WiredHandler;
import com.eu.habbo.habbohotel.wired.WiredTriggerType;
import com.eu.habbo.messages.ICallable;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.galaxyservers.commands.OndeTaCommand;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FurnitureClickedEvent implements ICallable
{
    public void call(final MessageHandler messageHandler) {

        final int itemId = messageHandler.packet.readInt();
        final int state = messageHandler.packet.readInt();
        final Room room = messageHandler.client.getHabbo().getHabboInfo().getCurrentRoom();
        final HabboItem item = room.getHabboItem(itemId);

        /// Ondeta
        if (messageHandler.client.getHabbo().getHabboStats().cache.containsKey(OndeTaCommand.FURNIDATA_KEY)) {
            messageHandler.isCancelled = true;
            if (room != null) {
                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     PreparedStatement statement = connection.prepareStatement("SELECT page_id,item_ids,(SELECT caption FROM catalog_pages WHERE id = page_id) as pagename FROM catalog_items WHERE item_ids = ?")) {
                     statement.setInt(1, item.getBaseItem().getId());
                    try (ResultSet set = statement.executeQuery()) {
                        while (set.next()) {
                            messageHandler.client.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_ondeta.2").replace("%pagename%", set.getString("pagename")));
                        }
                    }

                } catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }

            }
        }
    }
}


