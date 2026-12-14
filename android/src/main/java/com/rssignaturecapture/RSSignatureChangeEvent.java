package com.rssignaturecapture;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/** "topChange" via EventDispatcher instead of the legacy RCTEventEmitter. */
public class RSSignatureChangeEvent extends Event<RSSignatureChangeEvent> {
  private final WritableMap mPayload;

  public RSSignatureChangeEvent(int surfaceId, int viewTag, WritableMap payload) {
    super(surfaceId, viewTag);
    mPayload = payload;
  }

  @Override
  public String getEventName() {
    return "topChange";
  }

  // Each save/drag is its own event: never merge two of them.
  @Override
  public boolean canCoalesce() {
    return false;
  }

  @Override
  protected WritableMap getEventData() {
    return mPayload;
  }
}
