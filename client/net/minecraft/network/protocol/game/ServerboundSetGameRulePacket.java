package net.minecraft.network.protocol.game;

import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketType;
import net.minecraft.world.level.gamerules.GameRule;

public record ServerboundSetGameRulePacket(List<Entry> entries) implements Packet<ServerGamePacketListener> {
   public static final StreamCodec<RegistryFriendlyByteBuf, ServerboundSetGameRulePacket> STREAM_CODEC;

   public ServerboundSetGameRulePacket {
      super();
   }

   public PacketType<ServerboundSetGameRulePacket> type() {
      return GamePacketTypes.SERVERBOUND_SET_GAME_RULE;
   }

   public void handle(final ServerGamePacketListener listener) {
      listener.handleSetGameRule(this);
   }

   static {
      STREAM_CODEC = StreamCodec.composite(ServerboundSetGameRulePacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list(256)), ServerboundSetGameRulePacket::entries, ServerboundSetGameRulePacket::new);
   }

   public static record Entry(Holder<GameRule<?>> gameRule, String value) {
      public static final StreamCodec<RegistryFriendlyByteBuf, Entry> STREAM_CODEC;

      public Entry {
         super();
      }

      static {
         STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.holderRegistry(Registries.GAME_RULE), Entry::gameRule, ByteBufCodecs.stringUtf8(64), Entry::value, Entry::new);
      }
   }
}
