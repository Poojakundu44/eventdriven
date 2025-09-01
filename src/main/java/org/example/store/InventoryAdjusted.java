package org.example.store;

public class InventoryAdjusted {


    private String sku;
    private int delta;
    private String eventId;

    public InventoryAdjusted() {
    }

    public InventoryAdjusted(String sku, int delta, String eventId) {
        this.sku = sku;
        this.delta = delta;
        this.eventId = eventId;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public int getDelta() {
        return delta;
    }

    public void setDelta(int delta) {
        this.delta = delta;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }
}
