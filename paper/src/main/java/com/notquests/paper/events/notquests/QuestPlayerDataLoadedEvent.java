package com.notquests.paper.events.notquests;

import com.notquests.paper.structs.QuestPlayer;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Fired after a QuestPlayer's data has finished loading from the database.
 * At this point, getActiveQuests(), getCompletedObjectives(), etc. are all populated.
 */
public class QuestPlayerDataLoadedEvent extends Event {

  private static final HandlerList HANDLERS = new HandlerList();
  private final QuestPlayer questPlayer;

  public QuestPlayerDataLoadedEvent(final QuestPlayer questPlayer) {
    super(true);
    this.questPlayer = questPlayer;
  }

  public static HandlerList getHandlerList() {
    return HANDLERS;
  }

  @NotNull
  @Override
  public HandlerList getHandlers() {
    return HANDLERS;
  }

  public QuestPlayer getQuestPlayer() {
    return this.questPlayer;
  }
}
